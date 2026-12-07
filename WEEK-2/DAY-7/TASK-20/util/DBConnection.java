package util;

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

        st.executeUpdate("CREATE DATABASE IF NOT EXISTS student_academic_db");

        st.close();
        con.close();

        con = DriverManager.getConnection(
            url + "student_academic_db", username, password
        );

        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS students (" +
            "student_id INT PRIMARY KEY, " +
            "student_name VARCHAR(100), " +
            "department VARCHAR(50), " +
            "age INT)"
        );

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS marks (" +
            "mark_id INT PRIMARY KEY, " +
            "student_id INT, " +
            "subject VARCHAR(50), " +
            "marks INT, " +
            "FOREIGN KEY(student_id) REFERENCES students(student_id) ON DELETE CASCADE)"
        );

        stmt.close();

        return con;
    }
}