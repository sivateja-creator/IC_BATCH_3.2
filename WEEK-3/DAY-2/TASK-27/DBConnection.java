import java.sql.*;

public class DBConnection {

    public static Connection getConnection(String database) {

        String url = "jdbc:mysql://localhost:3306/" + database;
        String username = "root";
        String password = "mysql@123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(url, username, password);

        } catch (Exception e) {
            System.out.println("Connection Failed: " + e.getMessage());
            return null;
        }
    }
}