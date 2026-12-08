import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    Connection con = DBConnection.getConnection("company_db");

    public void insertEmployee(Employee e) throws Exception {

        String sql = "INSERT INTO employees(employee_name,designation,department,salary) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, e.getEmployeeName());
        ps.setString(2, e.getDesignation());
        ps.setString(3, e.getDepartment());
        ps.setDouble(4, e.getSalary());

        ps.executeUpdate();

        System.out.println("Employee Inserted Successfully!");

        ps.close();
    }

    public ArrayList<Employee> getAllEmployees() throws Exception {

        ArrayList<Employee> list = new ArrayList<>();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        while (rs.next()) {

            Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("designation"),
                    rs.getString("department"),
                    rs.getDouble("salary"));

            list.add(e);
        }

        rs.close();
        st.close();

        return list;
    }

    public Employee searchEmployee(int id) throws Exception {

        String sql = "SELECT * FROM employees WHERE employee_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Employee e = null;

        if (rs.next()) {

            e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("designation"),
                    rs.getString("department"),
                    rs.getDouble("salary"));
        }

        rs.close();
        ps.close();

        return e;
    }

    public void updateSalary(int id, double salary) throws Exception {

        String sql = "UPDATE employees SET salary=? WHERE employee_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Salary Updated Successfully!" : "Employee Not Found!");

        ps.close();
    }

    public void deleteEmployee(int id) throws Exception {

        String sql = "DELETE FROM employees WHERE employee_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Employee Deleted Successfully!" : "Employee Not Found!");

        ps.close();
    }

    public void closeConnection() throws Exception {
        if (con != null) {
            con.close();
        }
    }
}