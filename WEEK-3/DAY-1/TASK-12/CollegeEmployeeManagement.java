import java.util.Scanner;

class Employee {

    int employeeId;
    String name;
    String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    double calculateSalary() {
        return 0;
    }
}

class TeachingStaff extends Employee {

    String subject;
    int teachingHours;

    TeachingStaff(int employeeId, String name, String department,
            String subject, int teachingHours) {

        super(employeeId, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }

    @Override
    double calculateSalary() {
        return teachingHours * 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\nTeaching Staff Details");
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class NonTeachingStaff extends Employee {

    String jobRole;
    int workingHours;

    NonTeachingStaff(int employeeId, String name, String department,
            String jobRole, int workingHours) {

        super(employeeId, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

    @Override
    double calculateSalary() {
        return workingHours * 200;
    }

    @Override
    void displayDetails() {
        System.out.println("\nNon-Teaching Staff Details");
        super.displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

public class CollegeEmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Teaching Staff");
        System.out.println("2. Non-Teaching Staff");

        System.out.print("Choose Employee Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        if (choice == 1) {

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Teaching Hours: ");
            int hours = sc.nextInt();

            if (hours < 0) {
                System.out.println("Invalid Hours!");
            } else {
                TeachingStaff teacher = new TeachingStaff(id, name, department, subject, hours);

                teacher.displayDetails();
            }

        } else if (choice == 2) {

            System.out.print("Enter Job Role: ");
            String role = sc.nextLine();

            System.out.print("Enter Working Hours: ");
            int hours = sc.nextInt();

            if (hours < 0) {
                System.out.println("Invalid Hours!");
            } else {
                NonTeachingStaff staff = new NonTeachingStaff(id, name, department, role, hours);

                staff.displayDetails();
            }

        } else {
            System.out.println("Invalid Employee Type!");
        }

        sc.close();
    }
}