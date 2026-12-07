import java.util.Scanner;

public class OnlineDeliveryCharge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Order Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Delivery Distance: ");
        double distance = sc.nextDouble();

        System.out.print("Are You a Member? (yes/no): ");
        String member = sc.next();

        double charge = 0;

        if (amount < 0 || distance <= 0 ||
                (!member.equalsIgnoreCase("yes") &&
                        !member.equalsIgnoreCase("no"))) {

            System.out.println("Invalid Input!");

        } else if (amount >= 1000 ||
                (member.equalsIgnoreCase("yes") && amount >= 500)) {

            charge = 0;

        } else if (distance <= 5) {

            charge = 30;

        } else {

            charge = 50;
        }

        if (amount >= 0 && distance > 0 &&
                (member.equalsIgnoreCase("yes") ||
                        member.equalsIgnoreCase("no"))) {

            System.out.println("\nOrder Amount: Rs." + amount);
            System.out.println("Delivery Charge: Rs." + charge);
            System.out.println("Final Amount: Rs." + (amount + charge));
        }

        sc.close();
    }
}