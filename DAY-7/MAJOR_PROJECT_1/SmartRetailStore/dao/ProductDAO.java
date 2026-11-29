package dao;

import model.Product;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** All JDBC operations for the products table. */
public class ProductDAO {

    private static final String SELECT =
            "SELECT product_id, product_name, category, price, stock_quantity, supplier FROM products";

    private Product map(ResultSet rs) throws SQLException {
        return new Product(rs.getInt("product_id"), rs.getString("product_name"),
                rs.getString("category"), rs.getDouble("price"),
                rs.getInt("stock_quantity"), rs.getString("supplier"));
    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT + " ORDER BY product_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    /** Inserts a product and logs the opening stock. Returns the generated product ID. */
    public int insertProduct(Product p) throws SQLException {
        String sql = "INSERT INTO products (product_name, category, price, stock_quantity, supplier) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, p.getProductName());
                ps.setString(2, p.getCategory());
                ps.setDouble(3, p.getPrice());
                ps.setInt(4, p.getStockQuantity());
                ps.setString(5, p.getSupplier());
                ps.executeUpdate();
                int id;
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    id = keys.getInt(1);
                }
                if (p.getStockQuantity() > 0) {
                    InventoryDAO.insertHistory(con, id, "STOCK_IN", p.getStockQuantity());
                }
                con.commit();
                return id;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public boolean updatePrice(int productId, double newPrice) throws SQLException {
        String sql = "UPDATE products SET price = ? WHERE product_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setInt(2, productId);
            return ps.executeUpdate() > 0;
        }
    }

    /** Sets the stock to a new value and records the difference in stock_history. */
    public boolean updateStock(int productId, int newQuantity) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                int oldQuantity;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT stock_quantity FROM products WHERE product_id = ? FOR UPDATE")) {
                    ps.setInt(1, productId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }
                        oldQuantity = rs.getInt(1);
                    }
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE products SET stock_quantity = ? WHERE product_id = ?")) {
                    ps.setInt(1, newQuantity);
                    ps.setInt(2, productId);
                    ps.executeUpdate();
                }
                int diff = newQuantity - oldQuantity;
                if (diff > 0) {
                    InventoryDAO.insertHistory(con, productId, "STOCK_IN", diff);
                } else if (diff < 0) {
                    InventoryDAO.insertHistory(con, productId, "ADJUSTMENT", -diff);
                }
                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public boolean isReferencedBySales(int productId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM sale_items WHERE product_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    /** Deletes the product (its stock_history rows are removed by ON DELETE CASCADE). */
    public boolean deleteProduct(int productId) throws SQLException {
        String sql = "DELETE FROM products WHERE product_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            return ps.executeUpdate() > 0;
        }
    }
}
