import java.sql.*;

public class Task2DisplayEmployees {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection("company_db");

        if (con == null) {
            return;
        }

        String sql = "SELECT * FROM employees";

        try {
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== EMPLOYEE RECORDS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("-------------------------");
                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
            }

            if (!found) {
                System.out.println("No Employee Records Found!");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}