import java.sql.*;
import java.util.HashMap;

public class EmployeeDAO {

    public HashMap<Integer, Employee> getAllEmployees() throws Exception {
        HashMap<Integer, Employee> employees = new HashMap<>();

        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Employee employee = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employees.put(employee.getEmployeeId(), employee);
            }
        }

        return employees;
    }

    public void insertEmployee(Employee employee) throws Exception {
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employee.getEmployeeId());
            ps.setString(2, employee.getEmployeeName());
            ps.setString(3, employee.getDepartment());
            ps.setDouble(4, employee.getSalary());

            ps.executeUpdate();
            System.out.println("Employee inserted successfully!");
        }
    }

    public boolean updateSalary(int id, double salary) throws Exception {
        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws Exception {
        String query = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}