import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        try {
            while (true) {
                System.out.println("\n--- Employee Department Management ---");
                System.out.println("1. Add Department");
                System.out.println("2. Add Developer");
                System.out.println("3. Add Tester");
                System.out.println("4. Add Manager");
                System.out.println("5. Display Employees Department-wise");
                System.out.println("6. Search Employee");
                System.out.println("7. Display Employee Names with Departments");
                System.out.println("8. Calculate Employee Bonuses");
                System.out.println("9. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Department ID: ");
                        int deptId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Department Name: ");
                        String deptName = sc.nextLine();

                        Department department = new Department(deptId, deptName);
                        dao.insertDepartment(department);
                        break;

                    case 2:
                    case 3:
                    case 4:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        System.out.print("Enter Department ID: ");
                        deptId = sc.nextInt();

                        if (salary < 0) {
                            System.out.println("Invalid salary!");
                            break;
                        }

                        Department dept = new Department(deptId, "");

                        Employee employee;

                        if (choice == 2) {
                            employee = new Developer(id, name, salary, dept);
                            dao.insertEmployee(employee, "Developer");
                        } else if (choice == 3) {
                            employee = new Tester(id, name, salary, dept);
                            dao.insertEmployee(employee, "Tester");
                        } else {
                            employee = new Manager(id, name, salary, dept);
                            dao.insertEmployee(employee, "Manager");
                        }
                        break;

                    case 5:
                        dao.displayEmployeesByDepartment();
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();
                        dao.searchEmployee(id);
                        break;

                    case 7:
                        dao.displayEmployeeNamesWithDepartments();
                        break;

                    case 8:
                        dao.calculateEmployeeBonuses();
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