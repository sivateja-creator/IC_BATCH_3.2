import java.util.*;

public class EmployeeAttendance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<Integer> employees = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE ATTENDANCE SYSTEM =====");
            System.out.println("1. Employee Check In");
            System.out.println("2. Employee Check Out");
            System.out.println("3. Display Present Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Total Employees Present");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    if (employees.contains(id)) {
                        System.out.println("Employee Already Checked In!");
                    } else {
                        employees.add(id);
                        System.out.println("Employee Checked In Successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int removeId = sc.nextInt();

                    if (employees.remove(Integer.valueOf(removeId))) {
                        System.out.println("Employee Checked Out Successfully!");
                    } else {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No Employees Present!");
                    } else {
                        System.out.println("\nPresent Employee IDs:");

                        for (int employee : employees) {
                            System.out.println(employee);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();

                    if (employees.contains(searchId)) {
                        System.out.println("Employee Is Present!");
                    } else {
                        System.out.println("Employee Is Not Present!");
                    }
                    break;

                case 5:
                    System.out.println("Total Employees Present: " + employees.size());
                    break;

                case 6:
                    System.out.println("Attendance System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}