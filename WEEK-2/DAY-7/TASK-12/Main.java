import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            EmployeeOperations operations = new EmployeeOperations();

            while (true) {
                System.out.println("\n--- Employee Management Using HashMap ---");
                System.out.println("1. Display All Employees");
                System.out.println("2. Search Employee");
                System.out.println("3. Check Employee ID");
                System.out.println("4. Add Employee");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Remove Employee");
                System.out.println("7. Display Employees By Department");
                System.out.println("8. Display Total Employees");
                System.out.println("9. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        operations.displayAllEmployees();
                        break;

                    case 2:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        operations.searchEmployee(id);
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();
                        operations.checkEmployee(id);
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        if (salary < 0) {
                            System.out.println("Invalid salary!");
                            break;
                        }

                        Employee employee = new Employee(id, name, department, salary);
                        operations.addEmployee(employee);
                        break;

                    case 5:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        salary = sc.nextDouble();

                        operations.updateEmployeeSalary(id, salary);
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();
                        operations.removeEmployee(id);
                        break;

                    case 7:
                        System.out.print("Enter Department: ");
                        department = sc.nextLine();
                        operations.displayByDepartment(department);
                        break;

                    case 8:
                        operations.displayTotalEmployees();
                        break;

                    case 9:
                        System.out.println("Employee Management System Closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}