import java.sql.*;
import java.util.*;

public class Task5DeleteProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("inventory_db");

        if (con == null) {
            return;
        }

        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM products WHERE product_id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product ID Not Found!");
            }

            System.out.println("Affected Rows: " + rows);

            String selectSql = "SELECT * FROM products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectSql);

            System.out.println("\n===== REMAINING PRODUCTS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("-------------------------");
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
            }

            if (!found) {
                System.out.println("No Products Available!");
            }

            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}