import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        int choice;

        try {

            do {

                System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
                System.out.println("1. Insert Employee");
                System.out.println("2. Display Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Salary");
                System.out.println("5. Delete Employee");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Department: ");
                        String department = sc.nextLine();

                        System.out.print("Salary: ");
                        double salary = sc.nextDouble();

                        Employee e = new Employee(name, designation, department, salary);

                        service.addEmployee(e);
                        break;

                    case 2:
                        service.displayEmployees();
                        break;

                    case 3:

                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        service.searchEmployee(id);
                        break;

                    case 4:

                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        salary = sc.nextDouble();

                        service.updateSalary(id, salary);
                        break;

                    case 5:

                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();

                        service.deleteEmployee(id);
                        break;

                    case 6:
                        System.out.println("Employee System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {

            try {
                service.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            sc.close();
        }
    }
}