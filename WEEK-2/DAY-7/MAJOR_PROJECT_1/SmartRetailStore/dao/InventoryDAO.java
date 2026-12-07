package dao;

import model.StockHistory;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAO {

    /** Inserts one stock_history row using an already open connection (so it can join a transaction). */
    static void insertHistory(Connection con, int productId, String type, int qty) throws SQLException {
        String sql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ps.setString(2, type);
            ps.setInt(3, qty);
            ps.setDate(4, Date.valueOf(LocalDate.now()));
            ps.executeUpdate();
        }
    }

    /** Adds stock and records STOCK_IN. Both steps succeed together or fail together. */
    public boolean addStock(int productId, int quantity) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                int rows;
                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?")) {
                    ps.setInt(1, quantity);
                    ps.setInt(2, productId);
                    rows = ps.executeUpdate();
                }
                if (rows == 0) {
                    con.rollback();
                    return false;
                }
                insertHistory(con, productId, "STOCK_IN", quantity);
                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public List<StockHistory> getStockHistory() throws SQLException {
        List<StockHistory> list = new ArrayList<>();
        String sql = "SELECT h.history_id, h.product_id, p.product_name, h.change_type, h.quantity, h.change_date "
                + "FROM stock_history h JOIN products p ON p.product_id = h.product_id "
                + "ORDER BY h.history_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new StockHistory(rs.getInt(1), rs.getInt(2), rs.getString(3),
                        rs.getString(4), rs.getInt(5), rs.getDate(6).toLocalDate()));
            }
        }
        return list;
    }
}
