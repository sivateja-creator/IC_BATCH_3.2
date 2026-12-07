import java.util.Scanner;

class DigitalWallet {

    private int userId;
    private String username;
    private double walletBalance;

    DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;
        this.walletBalance = walletBalance;
    }

    void addMoney(double amount) {

        if (amount > 0) {
            walletBalance += amount;

            System.out.println("\nMoney Added Successfully!");
            System.out.println("Added Amount: Rs." + amount);
            System.out.println("Current Balance: Rs." + walletBalance);
        } else {
            System.out.println("Invalid Amount! Enter a positive amount.");
        }
    }

    void makePayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Payment Amount!");
        } else if (amount > walletBalance) {
            System.out.println("Insufficient Wallet Balance!");
        } else {
            walletBalance -= amount;

            System.out.println("\nPayment Successful!");
            System.out.println("Payment Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + walletBalance);
        }
    }

    void displayDetails() {
        System.out.println("\nWallet Details");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: Rs." + walletBalance);
    }
}

public class ECommerceWallet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Initial Wallet Balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Initial balance cannot be negative!");
            sc.close();
            return;
        }

        DigitalWallet wallet = new DigitalWallet(id, username, balance);

        wallet.displayDetails();

        System.out.print("\nEnter Amount to Add: ");
        double addAmount = sc.nextDouble();

        wallet.addMoney(addAmount);

        System.out.print("\nEnter Payment Amount: ");
        double payment = sc.nextDouble();

        wallet.makePayment(payment);

        wallet.displayDetails();

        sc.close();
    }
}