package dao;

import model.CartItem;
import model.Sale;
import model.SaleItem;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SalesDAO {

    /**
     * Checkout using a JDBC transaction.
     * 1) disable auto-commit  2) insert sale  3) insert sale items
     * 4) reduce stock         5) insert stock history  6) commit, or roll back on any failure.
     * Returns the generated sale ID.
     */
    public int checkout(int customerId, List<CartItem> items, String paymentMode, double total) throws SQLException {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);                       // step 1

            int saleId;
            String saleSql = "INSERT INTO sales (customer_id, sale_date, total_amount, payment_mode) VALUES (?,?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(saleSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, customerId);
                ps.setDate(2, Date.valueOf(LocalDate.now()));
                ps.setDouble(3, total);
                ps.setString(4, paymentMode);
                ps.executeUpdate();                         // step 2
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    saleId = keys.getInt(1);
                }
            }

            String itemSql = "INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES (?,?,?,?,?)";
            String stockSql = "UPDATE products SET stock_quantity = stock_quantity - ? "
                    + "WHERE product_id = ? AND stock_quantity >= ?";
            try (PreparedStatement itemPs = con.prepareStatement(itemSql);
                 PreparedStatement stockPs = con.prepareStatement(stockSql)) {
                for (CartItem ci : items) {
                    int pid = ci.getProduct().getProductId();

                    itemPs.setInt(1, saleId);               // step 3
                    itemPs.setInt(2, pid);
                    itemPs.setInt(3, ci.getQuantity());
                    itemPs.setDouble(4, ci.getProduct().getPrice());
                    itemPs.setDouble(5, ci.getSubtotal());
                    itemPs.executeUpdate();

                    stockPs.setInt(1, ci.getQuantity());    // step 4
                    stockPs.setInt(2, pid);
                    stockPs.setInt(3, ci.getQuantity());
                    if (stockPs.executeUpdate() == 0) {
                        throw new SQLException("Insufficient stock for product ID " + pid);
                    }

                    InventoryDAO.insertHistory(con, pid, "SALE", ci.getQuantity());   // step 5
                }
            }
            con.commit();                                   // step 6
            return saleId;
        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    System.out.println("Rollback failed: " + ex.getMessage());
                }
            }
            throw e;
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

    /** Returns all sales in order (oldest first) as a LinkedHashMap keyed by sale ID. */
    public LinkedHashMap<Integer, Sale> getAllSales() throws SQLException {
        LinkedHashMap<Integer, Sale> map = new LinkedHashMap<>();
        String sql = "SELECT sale_id, customer_id, sale_date, total_amount, payment_mode "
                + "FROM sales ORDER BY sale_date, sale_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sale s = new Sale(rs.getInt(1), rs.getInt(2), rs.getDate(3).toLocalDate(),
                        rs.getDouble(4), rs.getString(5));
                map.put(s.getSaleId(), s);
            }
        }
        return map;
    }

    private SaleItem mapItem(ResultSet rs) throws SQLException {
        return new SaleItem(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getString(4),
                rs.getInt(5), rs.getDouble(6), rs.getDouble(7));
    }

    private static final String ITEM_SELECT =
            "SELECT si.sale_item_id, si.sale_id, si.product_id, p.product_name, si.quantity, si.price, si.subtotal "
                    + "FROM sale_items si JOIN products p ON p.product_id = si.product_id ";

    public List<SaleItem> getSaleItems(int saleId) throws SQLException {
        List<SaleItem> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(ITEM_SELECT + "WHERE si.sale_id = ? ORDER BY si.sale_item_id")) {
            ps.setInt(1, saleId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapItem(rs));
                }
            }
        }
        return list;
    }

    public List<SaleItem> getAllSaleItems() throws SQLException {
        List<SaleItem> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(ITEM_SELECT + "ORDER BY si.sale_item_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapItem(rs));
            }
        }
        return list;
    }
}
