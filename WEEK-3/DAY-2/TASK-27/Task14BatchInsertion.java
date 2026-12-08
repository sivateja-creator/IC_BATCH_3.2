import java.sql.*;
import java.util.*;

public class Task14BatchInsertion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("company_db");

        if (con == null)
            return;

        String sql = "INSERT INTO employees(employee_name, designation, department, salary) VALUES(?,?,?,?)";

        PreparedStatement ps = null;

        int successful = 0;

        try {

            ps = con.prepareStatement(sql);

            System.out.println("===== EMPLOYEE BATCH INSERTION =====");

            for (int i = 1; i <= 10; i++) {

                System.out.println("\nEnter Employee " + i + " Details");

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Designation: ");
                String designation = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                if (salary < 0) {
                    System.out.println("Invalid Salary! Enter Again.");

                    i--;
                    continue;
                }

                ps.setString(1, name);
                ps.setString(2, designation);
                ps.setString(3, department);
                ps.setDouble(4, salary);

                ps.addBatch();
            }

            System.out.println("\nExecuting Batch...");

            int[] results = ps.executeBatch();

            for (int result : results) {

                if (result == Statement.EXECUTE_FAILED) {
                    continue;
                }

                successful++;
            }

            System.out.println("Batch Insertion Completed!");
            System.out.println("Successfully Processed Records: " + successful);

        } catch (BatchUpdateException e) {

            int[] results = e.getUpdateCounts();

            for (int result : results) {

                if (result != Statement.EXECUTE_FAILED) {
                    successful++;
                }
            }

            System.out.println("Batch Execution Failed!");
            System.out.println("Successfully Processed Records: " + successful);
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(e.getMessage());

        } finally {

            try {
                if (ps != null)
                    ps.close();
                con.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            sc.close();
        }
    }
}