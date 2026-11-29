import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) throws Exception {
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            ps.executeUpdate();
            System.out.println("Employee inserted successfully!");
        }
    }

    public void searchEmployee(int id) throws Exception {
        String query = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    displayEmployee(rs);
                } else {
                    System.out.println("Employee not found!");
                }
            }
        }
    }

    public void updateSalary(int id, double salary) throws Exception {
        String query = "UPDATE employees SET salary = ? WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
                searchEmployee(id);
            } else {
                System.out.println("Employee not found!");
            }
        }
    }

    public void updateSalary(int id, double percentage, boolean increment) throws Exception {
        String query = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, percentage);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary incremented successfully!");
                searchEmployee(id);
            } else {
                System.out.println("Employee not found!");
            }
        }
    }

    private void displayEmployee(ResultSet rs) throws Exception {
        System.out.println("\n--- Employee Details ---");
        System.out.println("Employee ID: " + rs.getInt("employeeId"));
        System.out.println("Name: " + rs.getString("employeeName"));
        System.out.println("Designation: " + rs.getString("designation"));
        System.out.println("Salary: " + rs.getDouble("salary"));
        System.out.println("Department: " + rs.getString("department"));
    }
}