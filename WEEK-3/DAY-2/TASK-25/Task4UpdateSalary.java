import java.sql.*;
import java.util.*;

public class Task4UpdateSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("company_db");

        if (con == null) {
            return;
        }

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();

        if (salary < 0) {
            System.out.println("Invalid Salary!");
            sc.close();
            return;
        }

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Salary Updated Successfully!");
                System.out.println("Affected Rows: " + rows);
            } else {
                System.out.println("Employee ID Not Found!");
                System.out.println("Affected Rows: " + rows);
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}