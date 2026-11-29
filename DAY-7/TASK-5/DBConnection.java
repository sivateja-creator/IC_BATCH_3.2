import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "mysql@123";

        Connection con = DriverManager.getConnection(url, username, password);

        Statement st = con.createStatement();
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS library_management_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "library_management_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS books (bookId INT PRIMARY KEY, bookName VARCHAR(100), author VARCHAR(100), availableCopies INT)");

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS members (memberId INT PRIMARY KEY, memberName VARCHAR(100), memberType VARCHAR(30))");

        stmt.close();

        return con;
    }
}