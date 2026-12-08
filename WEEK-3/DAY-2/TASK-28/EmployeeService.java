import java.util.*;

public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws Exception {
        if (e.getSalary() < 0) {
            System.out.println("Invalid Salary!");
            return;
        }

        dao.insertEmployee(e);
    }

    public void displayEmployees() throws Exception {

        ArrayList<Employee> list = dao.getAllEmployees();

        for (Employee e : list) {
            e.display();
        }

        if (list.isEmpty()) {
            System.out.println("No Employees Found!");
        }
    }

    public void searchEmployee(int id) throws Exception {

        Employee e = dao.searchEmployee(id);

        if (e != null) {
            e.display();
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    public void updateSalary(int id, double salary) throws Exception {

        if (salary < 0) {
            System.out.println("Invalid Salary!");
            return;
        }

        dao.updateSalary(id, salary);
    }

    public void deleteEmployee(int id) throws Exception {
        dao.deleteEmployee(id);
    }

    public void close() throws Exception {
        dao.closeConnection();
    }
}