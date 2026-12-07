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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS employee_department_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "employee_department_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS departments (departmentId INT PRIMARY KEY, departmentName VARCHAR(100))");

        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS employees (employeeId INT PRIMARY KEY, employeeName VARCHAR(100), salary DOUBLE, employeeType VARCHAR(30), departmentId INT, FOREIGN KEY (departmentId) REFERENCES departments(departmentId))");

        stmt.close();

        return con;
    }
}