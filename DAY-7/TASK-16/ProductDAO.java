import java.sql.*;
import java.util.ArrayList;

public class ProductDAO {

    public ArrayList<Product> getAllProducts() throws Exception {
        ArrayList<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Product product = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity")
                );

                products.add(product);
            }
        }

        return products;
    }

    public boolean updatePrice(int id, double price) throws Exception {
        String query = "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, price);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }
}