import java.util.Scanner;

abstract class Attendance {

    String employeeName;
    int employeeId;

    Attendance(String employeeName, int employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("\nEMPLOYEE ATTENDANCE REPORT");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {

    double loginTime;
    double logoutTime;
    double breakHours;

    OfficeAttendance(String name, int id, double login, double logout, double breaks) {
        super(name, id);
        loginTime = login;
        logoutTime = logout;
        breakHours = breaks;
    }

    @Override
    double calculateWorkingHours() {
        return logoutTime - loginTime - breakHours;
    }
}

class RemoteAttendance extends Attendance {

    double morningHours;
    double eveningHours;

    RemoteAttendance(String name, int id, double morning, double evening) {
        super(name, id);
        morningHours = morning;
        eveningHours = evening;
    }

    @Override
    double calculateWorkingHours() {
        return morningHours + eveningHours;
    }
}

public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EMPLOYEE ATTENDANCE SYSTEM");

        System.out.println("\n1. Office Attendance");
        System.out.println("2. Remote Attendance");

        System.out.print("Choose Attendance Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        Attendance attendance = null;

        if (choice == 1) {

            System.out.print("Enter Login Time (24-hour format): ");
            double login = sc.nextDouble();

            System.out.print("Enter Logout Time (24-hour format): ");
            double logout = sc.nextDouble();

            System.out.print("Enter Break Hours: ");
            double breaks = sc.nextDouble();

            if (login < 0 || logout > 24 || logout <= login ||
                    breaks < 0 || breaks >= logout - login) {
                System.out.println("Invalid Attendance Details!");
                sc.close();
                return;
            }

            attendance = new OfficeAttendance(name, id, login, logout, breaks);

        } else if (choice == 2) {

            System.out.print("Enter Morning Working Hours: ");
            double morning = sc.nextDouble();

            System.out.print("Enter Evening Working Hours: ");
            double evening = sc.nextDouble();

            if (morning < 0 || evening < 0) {
                System.out.println("Invalid Working Hours!");
                sc.close();
                return;
            }

            attendance = new RemoteAttendance(name, id, morning, evening);

        } else {

            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        attendance.displayAttendance();

        sc.close();
    }
}