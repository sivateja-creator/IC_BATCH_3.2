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
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS vehicle_rental_db");
        st.close();
        con.close();

        con = DriverManager.getConnection(url + "vehicle_rental_db", username, password);

        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS vehicles (" +
            "vehicleId INT PRIMARY KEY, " +
            "vehicleName VARCHAR(100), " +
            "vehicleType VARCHAR(50), " +
            "rentPerDay DOUBLE, " +
            "availability VARCHAR(20))"
        );

        stmt.close();

        return con;
    }
}