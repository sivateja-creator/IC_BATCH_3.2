import java.util.Scanner;

public class MobileRechargeWithTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Plan Rs.199");
        System.out.println("2. Plan Rs.299");
        System.out.println("3. Plan Rs.399");

        System.out.print("Select a plan: ");
        int choice = sc.nextInt();

        double amount = 0;

        if (choice == 1) {
            amount = 199;
        } else if (choice == 2) {
            amount = 299;
        } else if (choice == 3) {
            amount = 399;
        } else {
            System.out.println("Invalid Plan");
            return;
        }

        double tax = amount * 18 / 100;
        double total = amount + tax;

        System.out.println("Recharge Amount: Rs." + amount);
        System.out.println("Tax: Rs." + tax);
        System.out.println("Final Amount: Rs." + total);
    }
}