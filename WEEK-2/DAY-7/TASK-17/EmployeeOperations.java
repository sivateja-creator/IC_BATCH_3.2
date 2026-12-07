import java.util.Map;
import java.util.TreeMap;

public class EmployeeOperations {
    private TreeMap<Integer, Double> employees;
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

        for (Map.Entry<Integer, Double> entry : employees.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey());
            System.out.println("Salary: Rs. " + entry.getValue());
            System.out.println("---------------------------");
        }
    }

    public void searchSalary(int id) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID: " + id);
            System.out.println("Salary: Rs. " + employees.get(id));
        } else {
            System.out.println("Employee not found!");
        }
    }

    public void displayHighestSalary() {
        if (!employees.isEmpty()) {
            double highest = employees.values().stream()
                    .mapToDouble(Double::doubleValue)
                    .max().getAsDouble();

            System.out.println("Highest Salary: Rs. " + highest);
        } else {
            System.out.println("No employees found!");
        }
    }

    public void displayLowestSalary() {
        if (!employees.isEmpty()) {
            double lowest = employees.values().stream()
                    .mapToDouble(Double::doubleValue)
                    .min().getAsDouble();

            System.out.println("Lowest Salary: Rs. " + lowest);
        } else {
            System.out.println("No employees found!");
        }
    }

    public void displayAverageSalary() {
        if (!employees.isEmpty()) {
            double average = employees.values().stream()
                    .mapToDouble(Double::doubleValue)
                    .average().getAsDouble();

            System.out.println("Average Salary: Rs. " + average);
        } else {
            System.out.println("No employees found!");
        }
    }

    public void displayAbove50000() {
        boolean found = false;

        for (Map.Entry<Integer, Double> entry : employees.entrySet()) {
            if (entry.getValue() > 50000) {
                System.out.println("Employee ID: " + entry.getKey());
                System.out.println("Salary: Rs. " + entry.getValue());
                System.out.println("---------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees earning above Rs. 50000!");
        }
    }

    public void updateSalary(int id, double salary) throws Exception {
        if (employees.containsKey(id)) {
            if (dao.updateSalary(id, salary)) {
                employees.put(id, salary);
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Database update failed!");
            }
        } else {
            System.out.println("Employee not found!");
        }
    }
}