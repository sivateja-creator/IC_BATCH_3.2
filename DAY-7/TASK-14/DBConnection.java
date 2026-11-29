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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS customer_directory_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "customer_directory_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS customers (" +
            "customer_id INT PRIMARY KEY, " +
            "customer_name VARCHAR(100), " +
            "phone_number VARCHAR(15), " +
            "city VARCHAR(50))"
        );

        stmt.close();

        return con;
    }
}