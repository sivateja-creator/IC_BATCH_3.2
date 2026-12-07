import java.util.Scanner;

class Account {

    long accountNumber;
    String holderName;
    double balance;

    Account(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    double calculateCharges() {
        return 0;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends Account {

    double interestRate = 4.0;

    SavingsAccount(long accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateCharges() {
        return balance * interestRate / 100;
    }

    @Override
    void displayDetails() {
        System.out.println("\nSavings Account Details");
        super.displayDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: Rs." + calculateCharges());
        System.out.println("Final Balance: Rs." + (balance + calculateCharges()));
    }
}

class CurrentAccount extends Account {

    double serviceCharge = 500;

    CurrentAccount(long accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateCharges() {
        return serviceCharge;
    }

    @Override
    void displayDetails() {
        System.out.println("\nCurrent Account Details");
        super.displayDetails();
        System.out.println("Service Charge: Rs." + calculateCharges());
        System.out.println("Final Balance: Rs." + (balance - calculateCharges()));
    }
}

class FixedDepositAccount extends Account {

    double interestRate = 7.0;

    FixedDepositAccount(long accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateCharges() {
        return balance * interestRate / 100;
    }

    @Override
    void displayDetails() {
        System.out.println("\nFixed Deposit Account Details");
        super.displayDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: Rs." + calculateCharges());
        System.out.println("Maturity Amount: Rs." + (balance + calculateCharges()));
    }
}

public class BankingAccountTypes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.println("3. Fixed Deposit Account");

        System.out.print("Choose Account Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Number: ");
        long number = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Balance: ");
        double balance = sc.nextDouble();

        if (number <= 0 || balance < 0) {
            System.out.println("Invalid Account Number or Balance!");
            sc.close();
            return;
        }

        Account account = null;

        if (choice == 1) {
            account = new SavingsAccount(number, name, balance);
        } else if (choice == 2) {
            account = new CurrentAccount(number, name, balance);
        } else if (choice == 3) {
            account = new FixedDepositAccount(number, name, balance);
        } else {
            System.out.println("Invalid Account Type!");
            sc.close();
            return;
        }

        account.displayDetails();

        sc.close();
    }
}