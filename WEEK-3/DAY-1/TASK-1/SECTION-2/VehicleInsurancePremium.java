import java.util.Scanner;

public class VehicleInsurancePremium {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Truck");

        System.out.print("Select Vehicle Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Vehicle Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Engine Capacity (CC): ");
        int cc = sc.nextInt();

        double premium = 0;

        if (age < 0 || cc <= 0) {

            System.out.println("Invalid Input!");

        } else {

            switch (choice) {

                case 1:
                    premium = 5000;
                    break;

                case 2:
                    premium = 2000;
                    break;

                case 3:
                    premium = 10000;
                    break;

                default:
                    System.out.println("Invalid Vehicle Type!");
                    sc.close();
                    return;
            }

            if (age > 5) {
                premium = premium + (premium * 0.10);
            }

            if (cc > 1500) {
                premium = premium + 2000;
            }

            System.out.println("\n----- INSURANCE REPORT -----");
            System.out.println("Vehicle Age: " + age);
            System.out.println("Engine Capacity: " + cc + " CC");
            System.out.println("Insurance Premium: Rs." + premium);
        }

        sc.close();
    }
}