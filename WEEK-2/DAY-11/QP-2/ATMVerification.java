import java.util.Scanner;

public class ATMVerification {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        boolean success = false;

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter your 4-digit PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {

                System.out.println("Access Granted");
                success = true;
                break;

            } else {

                int remaining = 3 - i;

                if (remaining > 0) {
                    System.out.println("Incorrect PIN");
                    System.out.println("Remaining attempts: " + remaining);
                }
            }
        }

        if (success == false) {
            System.out.println("Account Temporarily Locked");
        }

        sc.close();
    }
}