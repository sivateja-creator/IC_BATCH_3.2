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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS hospital_management_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "hospital_management_db", username, password);

        Statement stmt = con.createStatement();
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS patients (patientId INT PRIMARY KEY, patientName VARCHAR(100), age INT, disease VARCHAR(100), doctorName VARCHAR(100), consultationFee DOUBLE)");
        stmt.close();

        return con;
    }
}