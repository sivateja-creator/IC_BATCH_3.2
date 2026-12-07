import java.util.Scanner;

abstract class Insurance {

    private int policyId;
    private String customerName;
    private double insuredAmount;

    Insurance(int policyId, String customerName, double insuredAmount) {
        this.policyId = policyId;
        this.customerName = customerName;
        this.insuredAmount = insuredAmount;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getInsuredAmount() {
        return insuredAmount;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("\nINSURANCE PREMIUM REPORT");
        System.out.println("Policy ID: " + policyId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Insured Amount: Rs." + insuredAmount);
        System.out.println("Insurance Premium: Rs." + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    private int carAge;

    CarInsurance(int id, String name, double amount, int carAge) {
        super(id, name, amount);
        this.carAge = carAge;
    }

    @Override
    double calculatePremium() {
        return getInsuredAmount() * 0.05 + carAge * 500;
    }
}

class BikeInsurance extends Insurance {

    private int engineCC;

    BikeInsurance(int id, String name, double amount, int engineCC) {
        super(id, name, amount);
        this.engineCC = engineCC;
    }

    @Override
    double calculatePremium() {
        return getInsuredAmount() * 0.03 + engineCC * 2;
    }
}

class HealthInsurance extends Insurance {

    private int age;

    HealthInsurance(int id, String name, double amount, int age) {
        super(id, name, amount);
        this.age = age;
    }

    @Override
    double calculatePremium() {
        return getInsuredAmount() * 0.04 + age * 100;
    }
}

public class VehicleInsuranceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("INSURANCE MANAGEMENT SYSTEM");

        System.out.println("\n1. Car Insurance");
        System.out.println("2. Bike Insurance");
        System.out.println("3. Health Insurance");

        System.out.print("Choose Insurance Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Policy ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Insured Amount: ");
        double amount = sc.nextDouble();

        if (id <= 0 || name.trim().isEmpty() || amount <= 0) {
            System.out.println("Invalid Insurance Details!");
            sc.close();
            return;
        }

        Insurance insurance = null;

        if (choice == 1) {

            System.out.print("Enter Car Age: ");
            int carAge = sc.nextInt();

            if (carAge < 0) {
                System.out.println("Invalid Car Age!");
                sc.close();
                return;
            }

            insurance = new CarInsurance(id, name, amount, carAge);

        } else if (choice == 2) {

            System.out.print("Enter Bike Engine CC: ");
            int engineCC = sc.nextInt();

            if (engineCC <= 0) {
                System.out.println("Invalid Engine Capacity!");
                sc.close();
                return;
            }

            insurance = new BikeInsurance(id, name, amount, engineCC);

        } else if (choice == 3) {

            System.out.print("Enter Customer Age: ");
            int age = sc.nextInt();

            if (age <= 0) {
                System.out.println("Invalid Age!");
                sc.close();
                return;
            }

            insurance = new HealthInsurance(id, name, amount, age);

        } else {

            System.out.println("Invalid Insurance Type!");
            sc.close();
            return;
        }

        insurance.displayReport();

        sc.close();
    }
}