import java.sql.*;
import java.util.*;

public class Task11EmployeeFiltering {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("company_db");

        if (con == null)
            return;

        int choice;

        try {
            do {
                System.out.println("\n===== EMPLOYEE DEPARTMENT FILTERING =====");
                System.out.println("1. Search by Department");
                System.out.println("2. Salary Above 40000");
                System.out.println("3. Salary Between 30000 and 60000");
                System.out.println("4. Sort Employees by Salary");
                System.out.println("5. Top 5 Highest Paid Employees");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                String sql;
                PreparedStatement ps;

                switch (choice) {

                    case 1:
                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        sql = "SELECT * FROM employees WHERE department=?";

                        ps = con.prepareStatement(sql);
                        ps.setString(1, department);

                        displayEmployees(ps);
                        break;

                    case 2:
                        sql = "SELECT * FROM employees WHERE salary > ?";

                        ps = con.prepareStatement(sql);
                        ps.setDouble(1, 40000);

                        displayEmployees(ps);
                        break;

                    case 3:
                        sql = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";

                        ps = con.prepareStatement(sql);
                        ps.setDouble(1, 30000);
                        ps.setDouble(2, 60000);

                        displayEmployees(ps);
                        break;

                    case 4:
                        sql = "SELECT * FROM employees ORDER BY salary ASC";

                        ps = con.prepareStatement(sql);

                        displayEmployees(ps);
                        break;

                    case 5:
                        sql = "SELECT * FROM employees ORDER BY salary DESC LIMIT ?";

                        ps = con.prepareStatement(sql);
                        ps.setInt(1, 5);

                        displayEmployees(ps);
                        break;

                    case 6:
                        System.out.println("Employee System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    static void displayEmployees(PreparedStatement ps) throws Exception {

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\n===== EMPLOYEE RECORDS =====");

        while (rs.next()) {

            found = true;

            System.out.println("--------------------");
            System.out.println("ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));
        }

        if (!found) {
            System.out.println("No Employees Found!");
        }

        rs.close();
        ps.close();
    }
}