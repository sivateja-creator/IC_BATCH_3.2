import java.sql.*;

public class ProductDAO implements ProductOperations {

    @Override
    public void addProduct(Product product) throws Exception {
        String query = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());

            ps.executeUpdate();
            System.out.println("Product added successfully!");
        }
    }

    @Override
    public void viewProducts() throws Exception {
        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                displayProduct(rs);
            }
        }
    }

    @Override
    public void searchProduct(int productId) throws Exception {
        String query = "SELECT * FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    displayProduct(rs);
                } else {
                    System.out.println("Product not found!");
                }
            }
        }
    }

    @Override
    public void updateProduct(Product product) throws Exception {
        String query = "UPDATE products SET productName = ?, category = ?, price = ?, stockQuantity = ? WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStockQuantity());
            ps.setInt(5, product.getProductId());

            if (ps.executeUpdate() > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found!");
            }
        }
    }

    @Override
    public void deleteProduct(int productId) throws Exception {
        String query = "DELETE FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found!");
            }
        }
    }

    @Override
    public void viewLowStockProducts() throws Exception {
        String query = "SELECT * FROM products WHERE stockQuantity < 10";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                displayProduct(rs);
                found = true;
            }

            if (!found) {
                System.out.println("No low-stock products found!");
            }
        }
    }

    private void displayProduct(ResultSet rs) throws Exception {
        System.out.println("\nProduct ID: " + rs.getInt("productId"));
        System.out.println("Product Name: " + rs.getString("productName"));
        System.out.println("Category: " + rs.getString("category"));
        System.out.println("Price: " + rs.getDouble("price"));
        System.out.println("Stock Quantity: " + rs.getInt("stockQuantity"));
        System.out.println("---------------------------");
    }
}