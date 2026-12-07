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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS library_book_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "library_book_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS books (" +
            "book_id INT PRIMARY KEY, " +
            "book_name VARCHAR(100), " +
            "author VARCHAR(100), " +
            "category VARCHAR(50), " +
            "available_copies INT)"
        );

        stmt.close();

        return con;
    }
}