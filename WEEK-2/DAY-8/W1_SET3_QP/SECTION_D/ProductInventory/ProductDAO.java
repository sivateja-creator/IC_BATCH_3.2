import java.sql.*;
import java.util.Scanner;

public class ProductDAO {

    Scanner sc;

    ProductDAO(Scanner sc) {
        this.sc = sc;
    }

    public void addProduct() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int quantity = sc.nextInt();

            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock Quantity: " + rs.getInt("stock_quantity"));
                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateProduct() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            String sql = "UPDATE products SET price = ? WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, price);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Updated Successfully!");
            else
                System.out.println("Product Not Found!");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteProduct() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Deleted Successfully!");
            else
                System.out.println("Product Not Found!");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}