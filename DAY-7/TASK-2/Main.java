import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        try {
            while (true) {
                System.out.println("\n--- Employee Salary Management ---");
                System.out.println("1. Insert Employee");
                System.out.println("2. Search Employee");
                System.out.println("3. Update Salary");
                System.out.println("4. Increment Salary by Percentage");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        Employee e = new Employee(id, name, designation, salary, department);
                        dao.insertEmployee(e);
                        break;

                    case 2:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();
                        dao.searchEmployee(id);
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        salary = sc.nextDouble();

                        dao.updateSalary(id, salary);
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter Increment Percentage: ");
                        double percentage = sc.nextDouble();

                        if (percentage <= 0) {
                            System.out.println("Enter a valid percentage!");
                        } else {
                            dao.updateSalary(id, percentage, true);
                        }
                        break;

                    case 5:
                        System.out.println("Program closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        sc.close();
    }
}