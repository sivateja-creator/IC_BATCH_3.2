import java.util.Scanner;

interface PaymentGateway {

    void makePayment();

    void refundPayment();
}

class UPI implements PaymentGateway {

    double amount;
    String upiId;

    UPI(double amount, String upiId) {
        this.amount = amount;
        this.upiId = upiId;
    }

    @Override
    public void makePayment() {
        System.out.println("\nUPI Payment Successful!");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount Paid: Rs." + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("\nUPI Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}

class CreditCard implements PaymentGateway {

    double amount;
    String cardHolder;
    String lastFourDigits;

    CreditCard(double amount, String cardHolder, String lastFourDigits) {
        this.amount = amount;
        this.cardHolder = cardHolder;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public void makePayment() {
        System.out.println("\nCredit Card Payment Successful!");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: **** **** **** " + lastFourDigits);
        System.out.println("Amount Paid: Rs." + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("\nCredit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}

class DebitCard implements PaymentGateway {

    double amount;
    String bankName;
    String lastFourDigits;

    DebitCard(double amount, String bankName, String lastFourDigits) {
        this.amount = amount;
        this.bankName = bankName;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public void makePayment() {
        System.out.println("\nDebit Card Payment Successful!");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Card Number: **** **** **** " + lastFourDigits);
        System.out.println("Amount Paid: Rs." + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("\nDebit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}

public class OnlineShoppingPaymentGateway {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ONLINE SHOPPING PAYMENT GATEWAY");

        System.out.println("\n1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Debit Card");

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

        PaymentGateway payment = null;

        if (choice == 1) {

            System.out.print("Enter UPI ID: ");
            String upiId = sc.nextLine();

            if (!upiId.matches("[A-Za-z0-9._-]+@[A-Za-z0-9]+")) {
                System.out.println("Invalid UPI ID!");
                sc.close();
                return;
            }

            payment = new UPI(amount, upiId);

        } else if (choice == 2) {

            System.out.print("Enter Card Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Last 4 Digits: ");
            String digits = sc.nextLine();

            if (!digits.matches("[0-9]{4}")) {
                System.out.println("Invalid Card Details!");
                sc.close();
                return;
            }

            payment = new CreditCard(amount, name, digits);

        } else if (choice == 3) {

            System.out.print("Enter Bank Name: ");
            String bank = sc.nextLine();

            System.out.print("Enter Last 4 Digits: ");
            String digits = sc.nextLine();

            if (!digits.matches("[0-9]{4}")) {
                System.out.println("Invalid Card Details!");
                sc.close();
                return;
            }

            payment = new DebitCard(amount, bank, digits);

        } else {

            System.out.println("Invalid Payment Method!");
            sc.close();
            return;
        }

        payment.makePayment();

        System.out.print("\nDo you want a refund? (1.Yes / 2.No): ");
        int refundChoice = sc.nextInt();

        if (refundChoice == 1) {
            payment.refundPayment();
        } else {
            System.out.println("Thank you for shopping!");
        }

        sc.close();
    }
}