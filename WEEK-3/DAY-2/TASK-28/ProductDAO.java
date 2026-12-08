import java.sql.*;
import java.util.*;

public class ProductDAO {

    Connection con = DBConnection.getConnection("inventory_db");

    public HashMap<Integer, Product> getAllProducts() throws Exception {

        HashMap<Integer, Product> map = new HashMap<>();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {

            Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"));

            map.put(p.getProductId(), p);
        }

        rs.close();
        st.close();

        return map;
    }

    public void updateQuantity(int id, int quantity) throws Exception {

        String sql = "UPDATE products SET quantity=? WHERE product_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, quantity);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Quantity Updated!" : "Product Not Found!");

        ps.close();
    }

    public void close() throws Exception {
        con.close();
    }
}