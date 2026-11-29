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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS banking_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "banking_db", username, password);

        Statement stmt = con.createStatement();
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS bank_accounts (accountId INT PRIMARY KEY, customerName VARCHAR(100), accountType VARCHAR(30), balance DOUBLE)");
        stmt.close();

        return con;
    }
}