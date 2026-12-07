import java.util.Scanner;

class EmployeeAccount {

    private int employeeId;
    private String username;
    private String password;
    private String accessLevel;

    EmployeeAccount(int employeeId, String username, String password, String accessLevel) {
        this.employeeId = employeeId;
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    boolean updatePassword(String oldPassword, String newPassword) {

        if (this.password.equals(oldPassword)) {

            if (newPassword.length() >= 6) {
                this.password = newPassword;
                return true;
            } else {
                System.out.println("New password must contain at least 6 characters.");
                return false;
            }

        } else {
            System.out.println("Incorrect old password!");
            return false;
        }
    }

    void displayDetails() {
        System.out.println("\nEmployee Details");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Username: " + username);
        System.out.println("Access Level: " + accessLevel);
        System.out.println("Password: ********");
    }
}

public class EmployeeAccessManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Access Level: ");
        String accessLevel = sc.nextLine();

        EmployeeAccount employee = new EmployeeAccount(id, username, password, accessLevel);

        employee.displayDetails();

        System.out.print("\nEnter Old Password: ");
        String oldPassword = sc.nextLine();

        System.out.print("Enter New Password: ");
        String newPassword = sc.nextLine();

        if (employee.updatePassword(oldPassword, newPassword)) {
            System.out.println("Password Updated Successfully!");
        }

        employee.displayDetails();

        sc.close();
    }
}