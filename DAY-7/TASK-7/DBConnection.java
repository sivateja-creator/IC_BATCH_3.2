import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "<YOUR_PASSWORD>";

        Connection con = DriverManager.getConnection(url, username, password);

        Statement st = con.createStatement();
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS shopping_order_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "shopping_order_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS customers (customerId INT PRIMARY KEY, customerName VARCHAR(100), email VARCHAR(100))");

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS products (productId INT PRIMARY KEY, productName VARCHAR(100), price DOUBLE)");

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS orders (orderId INT PRIMARY KEY, customerId INT, productId INT, quantity INT, totalAmount DOUBLE, FOREIGN KEY (customerId) REFERENCES customers(customerId), FOREIGN KEY (productId) REFERENCES products(productId))");

        stmt.close();

        return con;
    }
}