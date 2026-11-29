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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS employee_salary_ranking_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "employee_salary_ranking_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS employees (" +
            "employee_id INT PRIMARY KEY, " +
            "employee_name VARCHAR(100), " +
            "department VARCHAR(50), " +
            "salary DOUBLE)"
        );

        stmt.close();

        return con;
    }
}