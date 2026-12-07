import java.util.Scanner;

class Payment {

    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing Payment...");
    }
}

class UPIPayment extends Payment {

    String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("\nUPI Payment Successful!");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Transaction Completed Successfully!");
    }
}

class CardPayment extends Payment {

    String cardHolderName;
    String lastFourDigits;

    CardPayment(double amount, String cardHolderName, String lastFourDigits) {
        super(amount);
        this.cardHolderName = cardHolderName;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    void processPayment() {
        System.out.println("\nCard Payment Successful!");
        System.out.println("Card Holder: " + cardHolderName);
        System.out.println("Card Number: **** **** **** " + lastFourDigits);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Transaction Completed Successfully!");
    }
}

class NetBankingPayment extends Payment {

    String bankName;
    String accountHolderName;

    NetBankingPayment(double amount, String bankName, String accountHolderName) {
        super(amount);
        this.bankName = bankName;
        this.accountHolderName = accountHolderName;
    }

    @Override
    void processPayment() {
        System.out.println("\nNet Banking Payment Successful!");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Transaction Completed Successfully!");
    }
}

public class PaymentProcessingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("PAYMENT PROCESSING SYSTEM");

        System.out.println("\n1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Choose Payment Method: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Payment Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0) {
            System.out.println("Invalid Payment Amount!");
            sc.close();
            return;
        }

        Payment payment = null;

        if (choice == 1) {

            System.out.print("Enter UPI ID: ");
            String upiId = sc.nextLine();

            if (!upiId.matches("[A-Za-z0-9._-]+@[A-Za-z0-9]+")) {
                System.out.println("Invalid UPI ID!");
                sc.close();
                return;
            }

            payment = new UPIPayment(amount, upiId);

        } else if (choice == 2) {

            System.out.print("Enter Card Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Last 4 Digits of Card: ");
            String digits = sc.nextLine();

            if (!digits.matches("[0-9]{4}")) {
                System.out.println("Invalid Card Details!");
                sc.close();
                return;
            }

            payment = new CardPayment(amount, name, digits);

        } else if (choice == 3) {

            System.out.print("Enter Bank Name: ");
            String bank = sc.nextLine();

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            payment = new NetBankingPayment(amount, bank, name);

        } else {
            System.out.println("Invalid Payment Method!");
            sc.close();
            return;
        }

        payment.processPayment();

        sc.close();
    }
}