import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            EmployeeOperations operations = new EmployeeOperations();

            while (true) {
                System.out.println("\n--- Employee Salary Ranking ---");
                System.out.println("1. Display All Employee Salaries");
                System.out.println("2. Search Employee Salary");
                System.out.println("3. Display Highest Salary");
                System.out.println("4. Display Lowest Salary");
                System.out.println("5. Display Average Salary");
                System.out.println("6. Display Employees Above Rs. 50000");
                System.out.println("7. Update Employee Salary");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        operations.displayAllEmployees();
                        break;

                    case 2:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        operations.searchSalary(id);
                        break;

                    case 3:
                        operations.displayHighestSalary();
                        break;

                    case 4:
                        operations.displayLowestSalary();
                        break;

                    case 5:
                        operations.displayAverageSalary();
                        break;

                    case 6:
                        operations.displayAbove50000();
                        break;

                    case 7:
                        System.out.print("Enter Employee ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        double salary = sc.nextDouble();

                        if (salary < 0) {
                            System.out.println("Salary cannot be negative!");
                        } else {
                            operations.updateSalary(id, salary);
                        }
                        break;

                    case 8:
                        System.out.println("Employee Salary Management Closed!");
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