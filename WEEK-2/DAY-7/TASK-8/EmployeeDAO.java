import java.sql.*;

public class EmployeeDAO {

    public void insertDepartment(Department department) throws Exception {
        String query = "INSERT INTO departments VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, department.getDepartmentId());
            ps.setString(2, department.getDepartmentName());

            ps.executeUpdate();
            System.out.println("Department added successfully!");
        }
    }

    public void insertEmployee(Employee employee, String type) throws Exception {
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employee.getEmployeeId());
            ps.setString(2, employee.getEmployeeName());
            ps.setDouble(3, employee.getSalary());
            ps.setString(4, type);
            ps.setInt(5, employee.getDepartment().getDepartmentId());

            ps.executeUpdate();
            System.out.println("Employee inserted successfully!");
        }
    }

    public void displayEmployeesByDepartment() throws Exception {
        String query = "SELECT e.employeeId, e.employeeName, e.salary, e.employeeType, d.departmentName FROM employees e INNER JOIN departments d ON e.departmentId = d.departmentId ORDER BY d.departmentName";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                System.out.println("\nEmployee ID: " + rs.getInt("employeeId"));
                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Designation: " + rs.getString("employeeType"));
                System.out.println("Department: " + rs.getString("departmentName"));
                System.out.println("---------------------------");
                found = true;
            }

            if (!found) {
                System.out.println("No employees found!");
            }
        }
    }

    public void searchEmployee(int id) throws Exception {
        String query = "SELECT e.*, d.departmentName FROM employees e INNER JOIN departments d ON e.departmentId = d.departmentId WHERE e.employeeId = ?";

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

    public void displayEmployeeNamesWithDepartments() throws Exception {
        String query = "SELECT e.employeeName, d.departmentName FROM employees e INNER JOIN departments d ON e.departmentId = d.departmentId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Employee: " + rs.getString("employeeName"));
                System.out.println("Department: " + rs.getString("departmentName"));
                System.out.println("---------------------------");
            }
        }
    }

    public void calculateEmployeeBonuses() throws Exception {
        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                int id = rs.getInt("employeeId");
                String name = rs.getString("employeeName");
                double salary = rs.getDouble("salary");
                String type = rs.getString("employeeType");
                int departmentId = rs.getInt("departmentId");

                Department department = new Department(departmentId, "");

                Employee employee;

                if (type.equalsIgnoreCase("Developer")) {
                    employee = new Developer(id, name, salary, department);
                } else if (type.equalsIgnoreCase("Tester")) {
                    employee = new Tester(id, name, salary, department);
                } else {
                    employee = new Manager(id, name, salary, department);
                }

                System.out.println("\nEmployee: " + name);
                System.out.println("Designation: " + type);
                System.out.println("Salary: " + salary);
                System.out.println("Bonus: " + employee.calculateBonus());
                System.out.println("---------------------------");

                found = true;
            }

            if (!found) {
                System.out.println("No employees found!");
            }
        }
    }

    private void displayEmployee(ResultSet rs) throws Exception {
        System.out.println("\nEmployee ID: " + rs.getInt("employeeId"));
        System.out.println("Employee Name: " + rs.getString("employeeName"));
        System.out.println("Salary: " + rs.getDouble("salary"));
        System.out.println("Designation: " + rs.getString("employeeType"));
        System.out.println("Department: " + rs.getString("departmentName"));
    }
}