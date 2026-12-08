import java.util.*;

public class EmployeeSalaryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> names = new HashMap<>();
        HashMap<Integer, Double> salaries = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE SALARY MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display Employees Earning Above 50000");
            System.out.println("6. Display All Employees");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (names.containsKey(id)) {
                        System.out.println("Employee ID Already Exists!");
                    } else {
                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Employee Salary: ");
                        double salary = sc.nextDouble();

                        if (name.trim().isEmpty() || salary < 0) {
                            System.out.println("Invalid Employee Details!");
                        } else {
                            names.put(id, name);
                            salaries.put(id, salary);
                            System.out.println("Employee Added Successfully!");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();

                    if (names.containsKey(searchId)) {
                        System.out.println("Employee ID: " + searchId);
                        System.out.println("Employee Name: " + names.get(searchId));
                        System.out.println("Employee Salary: " + salaries.get(searchId));
                    } else {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    if (names.containsKey(updateId)) {
                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        if (newSalary < 0) {
                            System.out.println("Invalid Salary!");
                        } else {
                            salaries.put(updateId, newSalary);
                            System.out.println("Salary Updated Successfully!");
                        }
                    } else {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Remove: ");
                    int removeId = sc.nextInt();

                    if (names.containsKey(removeId)) {
                        names.remove(removeId);
                        salaries.remove(removeId);
                        System.out.println("Employee Removed Successfully!");
                    } else {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("\nEmployees Earning Above Rs.50000:");

                    for (int empId : names.keySet()) {
                        if (salaries.get(empId) > 50000) {
                            System.out.println("ID: " + empId);
                            System.out.println("Name: " + names.get(empId));
                            System.out.println("Salary: Rs." + salaries.get(empId));
                            System.out.println("--------------------");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Employees Found!");
                    }
                    break;

                case 6:
                    if (names.isEmpty()) {
                        System.out.println("No Employee Records Available!");
                    } else {
                        System.out.println("\n===== ALL EMPLOYEES =====");

                        for (int empId : names.keySet()) {
                            System.out.println("ID: " + empId);
                            System.out.println("Name: " + names.get(empId));
                            System.out.println("Salary: Rs." + salaries.get(empId));
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Employee Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}