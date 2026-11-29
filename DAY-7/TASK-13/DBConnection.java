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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS product_category_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "product_category_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS products (" +
            "product_id INT PRIMARY KEY, " +
            "product_name VARCHAR(100), " +
            "category VARCHAR(50), " +
            "price DOUBLE)"
        );

        stmt.close();

        return con;
    }
}