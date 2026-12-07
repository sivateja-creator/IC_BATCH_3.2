import java.sql.*;
import java.util.HashSet;

public class ProductDAO {

    public HashSet<String> getAllCategories() throws Exception {
        HashSet<String> categories = new HashSet<>();

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
        }

        return categories;
    }

    public void insertProduct(Product product) throws Exception {
        String query = "INSERT INTO products VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());

            ps.executeUpdate();
            System.out.println("Product inserted successfully!");
        }
    }
}