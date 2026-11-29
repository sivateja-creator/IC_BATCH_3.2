import java.util.HashMap;
import java.util.Map;

public class EmployeeOperations {
    private HashMap<Integer, Employee> employees;
    private EmployeeDAO dao;

    public EmployeeOperations() throws Exception {
        dao = new EmployeeDAO();
        employees = dao.getAllEmployees();
    }

    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.println("Key: " + entry.getKey());
            entry.getValue().display();
        }
    }

    public void searchEmployee(int id) {
        Employee employee = employees.get(id);

        if (employee != null) {
            employee.display();
        } else {
            System.out.println("Employee not found!");
        }
    }

    public void checkEmployee(int id) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists!");
        } else {
            System.out.println("Employee ID does not exist!");
        }
    }

    public void addEmployee(Employee employee) throws Exception {
        dao.insertEmployee(employee);
        employees.put(employee.getEmployeeId(), employee);
    }

    public void updateEmployeeSalary(int id, double salary) throws Exception {
        if (salary < 0) {
            System.out.println("Invalid salary!");
            return;
        }

        Employee employee = employees.get(id);

        if (employee != null) {
            if (dao.updateSalary(id, salary)) {
                employee.setSalary(salary);
                employees.put(id, employee);
                System.out.println("Salary updated successfully!");
            }
        } else {
            System.out.println("Employee not found!");
        }
    }

    public void removeEmployee(int id) throws Exception {
        if (employees.containsKey(id)) {
            if (dao.deleteEmployee(id)) {
                employees.remove(id);
                System.out.println("Employee deleted successfully!");
            }
        } else {
            System.out.println("Employee not found!");
        }
    }

    public void displayByDepartment(String department) {
        boolean found = false;

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            Employee employee = entry.getValue();

            if (employee.getDepartment().equalsIgnoreCase(department)) {
                employee.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department!");
        }
    }

    public void displayTotalEmployees() {
        System.out.println("Total Employees: " + employees.size());
    }
}