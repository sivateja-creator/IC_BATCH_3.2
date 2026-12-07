import java.util.Scanner;

class DeliveryEmployee {

    int employeeId;
    String name;
    double baseSalary;

    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void displaySalaryReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Base Salary: Rs." + baseSalary);
    }
}

class FullTimeDeliveryEmployee extends DeliveryEmployee {

    double allowance = 3000;

    FullTimeDeliveryEmployee(int employeeId, String name, double baseSalary) {
        super(employeeId, name, baseSalary);
    }

    @Override
    double calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    void displaySalaryReport() {
        System.out.println("\nFull-Time Employee Salary Report");
        super.displaySalaryReport();
        System.out.println("Fixed Allowance: Rs." + allowance);
        System.out.println("Final Salary: Rs." + calculateSalary());
    }
}

class PartTimeDeliveryEmployee extends DeliveryEmployee {

    int deliveriesCompleted;
    double paymentPerDelivery = 50;

    PartTimeDeliveryEmployee(int employeeId, String name, double baseSalary,
            int deliveriesCompleted) {

        super(employeeId, name, baseSalary);
        this.deliveriesCompleted = deliveriesCompleted;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (deliveriesCompleted * paymentPerDelivery);
    }

    @Override
    void displaySalaryReport() {
        System.out.println("\nPart-Time Employee Salary Report");
        super.displaySalaryReport();
        System.out.println("Deliveries Completed: " + deliveriesCompleted);
        System.out.println("Payment Per Delivery: Rs." + paymentPerDelivery);
        System.out.println("Delivery Earnings: Rs."
                + (deliveriesCompleted * paymentPerDelivery));
        System.out.println("Final Salary: Rs." + calculateSalary());
    }
}

public class FoodDeliveryEmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Full-Time Employee");
        System.out.println("2. Part-Time Employee");

        System.out.print("Choose Employee Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double salary = sc.nextDouble();

        if (id <= 0 || salary < 0) {
            System.out.println("Invalid Employee ID or Salary!");
            sc.close();
            return;
        }

        DeliveryEmployee employee = null;

        if (choice == 1) {

            employee = new FullTimeDeliveryEmployee(id, name, salary);

        } else if (choice == 2) {

            System.out.print("Enter Deliveries Completed: ");
            int deliveries = sc.nextInt();

            if (deliveries < 0) {
                System.out.println("Invalid Delivery Count!");
                sc.close();
                return;
            }

            employee = new PartTimeDeliveryEmployee(id, name, salary, deliveries);

        } else {
            System.out.println("Invalid Employee Type!");
            sc.close();
            return;
        }

        employee.displaySalaryReport();

        sc.close();
    }
}