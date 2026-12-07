import java.util.Scanner;

abstract class LeaveManagement {

    String employeeName;
    int employeeId;
    int leaveTaken;

    LeaveManagement(String name, int id, int leaveTaken) {
        employeeName = name;
        employeeId = id;
        this.leaveTaken = leaveTaken;
    }

    abstract int calculateLeaveBalance();

    void displayLeaveDetails() {
        System.out.println("\nEMPLOYEE LEAVE DETAILS");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Leave Taken: " + leaveTaken);
        System.out.println("Remaining Leave Balance: " + calculateLeaveBalance() + " days");
    }
}

class PermanentEmployee extends LeaveManagement {

    PermanentEmployee(String name, int id, int leaveTaken) {
        super(name, id, leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 24 - leaveTaken;
    }
}

class ContractEmployee extends LeaveManagement {

    ContractEmployee(String name, int id, int leaveTaken) {
        super(name, id, leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 12 - leaveTaken;
    }
}

public class EmployeeLeaveManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EMPLOYEE LEAVE MANAGEMENT");

        System.out.println("\n1. Permanent Employee");
        System.out.println("2. Contract Employee");

        System.out.print("Choose Employee Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Leaves Taken: ");
        int leaveTaken = sc.nextInt();

        LeaveManagement employee = null;

        if (choice == 1) {

            if (leaveTaken < 0 || leaveTaken > 24) {
                System.out.println("Invalid Leave Days! Maximum allowed: 24");
                sc.close();
                return;
            }

            employee = new PermanentEmployee(name, id, leaveTaken);

        } else if (choice == 2) {

            if (leaveTaken < 0 || leaveTaken > 12) {
                System.out.println("Invalid Leave Days! Maximum allowed: 12");
                sc.close();
                return;
            }

            employee = new ContractEmployee(name, id, leaveTaken);

        } else {

            System.out.println("Invalid Employee Type!");
            sc.close();
            return;
        }

        employee.displayLeaveDetails();

        sc.close();
    }
}