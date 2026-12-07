import java.util.*;

class ATM {
private long accountNumber;
private int pin;
private double balance;

public ATM(long accountNumber, int pin, double balance) {

    this.accountNumber = accountNumber;
    this.pin = pin;
    this.balance = balance;
}

boolean verifyPin(int enteredPin) {

    if (this.pin == enteredPin) {
        return true;
    }
    else {
        return false;
    }
}

void withdraw(int enteredPin, double amount) {

    if (verifyPin(enteredPin)) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount <= balance) {

            balance = balance - amount;

            System.out.println("Withdrawal successful!");
            System.out.println("Withdrawn Amount: " + amount);
            System.out.println("Remaining Balance: " + balance);
        }
        else {
            System.out.println("Insufficient Balance!");
        }

    }
    else {
        System.out.println("Incorrect PIN! Transaction denied.");
    }
}

void checkBalance(int enteredPin) {

    if (verifyPin(enteredPin)) {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: " + balance);

    }
    else {
        System.out.println("Incorrect PIN! Access Denied.");
    }
}

}

public class ATMTransactionSystem {

public static void main(String args[]) {

    ATM a1 = new ATM(1234567890L, 1234, 10000);

    a1.checkBalance(1234);

    a1.withdraw(1234, 2000);

    a1.checkBalance(1234);

    a1.withdraw(1111, 1000);

    a1.withdraw(1234, 20000);

    a1.withdraw(1234, -500);
}

}
