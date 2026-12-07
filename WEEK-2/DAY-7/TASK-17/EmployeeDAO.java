import java.sql.*;
import java.util.TreeMap;

public class EmployeeDAO {

    public TreeMap<Integer, Double> getAllEmployees() throws Exception {
        TreeMap<Integer, Double> employees = new TreeMap<>();

        String query = "SELECT employee_id, salary FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                employees.put(
                    rs.getInt("employee_id"),
                    rs.getDouble("salary")
                );
            }
        }

        return employees;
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
}