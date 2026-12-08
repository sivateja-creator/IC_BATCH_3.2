import java.sql.*;
import java.util.*;

public class Task13ProductInventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("inventory_db");

        if (con == null)
            return;

        int choice;

        try {

            do {

                System.out.println("\n===== PRODUCT INVENTORY ANALYSIS =====");
                System.out.println("1. Products Below 10 Quantity");
                System.out.println("2. Total Inventory Value");
                System.out.println("3. Search by Category");
                System.out.println("4. Most Expensive Product");
                System.out.println("5. Sort Products by Price");
                System.out.println("6. Update Stock Quantity");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                String sql;
                PreparedStatement ps;

                switch (choice) {

                    case 1:

                        sql = "SELECT * FROM products WHERE quantity < ?";

                        ps = con.prepareStatement(sql);
                        ps.setInt(1, 10);

                        displayProducts(ps);
                        break;

                    case 2:

                        sql = "SELECT SUM(price * quantity) AS total_value FROM products";

                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(sql);

                        if (rs.next()) {
                            System.out.println(
                                    "Total Inventory Value: ₹" +
                                            rs.getDouble("total_value"));
                        }

                        rs.close();
                        st.close();
                        break;

                    case 3:

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        sql = "SELECT * FROM products WHERE category=?";

                        ps = con.prepareStatement(sql);
                        ps.setString(1, category);

                        displayProducts(ps);
                        break;

                    case 4:

                        sql = "SELECT * FROM products ORDER BY price DESC LIMIT 1";

                        ps = con.prepareStatement(sql);

                        displayProducts(ps);
                        break;

                    case 5:

                        sql = "SELECT * FROM products ORDER BY price ASC";

                        ps = con.prepareStatement(sql);

                        displayProducts(ps);
                        break;

                    case 6:

                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Stock Quantity Received: ");
                        int stock = sc.nextInt();

                        if (stock <= 0) {
                            System.out.println("Invalid Stock Quantity!");
                            break;
                        }

                        sql = "UPDATE products SET quantity = quantity + ? WHERE product_id=?";

                        ps = con.prepareStatement(sql);

                        ps.setInt(1, stock);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Stock Updated Successfully!" : "Product Not Found!");

                        ps.close();
                        break;

                    case 7:
                        System.out.println("Inventory System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    static void displayProducts(PreparedStatement ps) throws Exception {

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\n===== PRODUCT DETAILS =====");

        while (rs.next()) {

            found = true;

            System.out.println("--------------------");
            System.out.println("Product ID: " + rs.getInt("product_id"));
            System.out.println("Name: " + rs.getString("product_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Price: " + rs.getDouble("price"));
            System.out.println("Quantity: " + rs.getInt("quantity"));
        }

        if (!found) {
            System.out.println("No Products Found!");
        }

        rs.close();
        ps.close();
    }
}