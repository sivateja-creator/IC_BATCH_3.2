import java.util.Scanner;

class MobileRecharge {

    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;
    private double rechargeBalance;

    MobileRecharge(String mobileNumber, String operator) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.rechargeBalance = 0;
    }

    boolean validateMobileNumber() {
        return mobileNumber.matches("[6-9][0-9]{9}");
    }

    void recharge(double amount, int days) {

        if (!validateMobileNumber()) {
            System.out.println("Invalid Mobile Number");
            return;
        }

        if (amount <= 0 || days <= 0) {
            System.out.println("Invalid Recharge Amount or Validity");
            return;
        }

        rechargeAmount = amount;
        validity = days;
        rechargeBalance += amount;

        System.out.println("\nRecharge Successful!");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Recharge Amount: Rs." + rechargeAmount);
        System.out.println("Validity: " + validity + " Days");
        System.out.println("Recharge Balance: Rs." + rechargeBalance);
    }

    void displayBalance() {
        System.out.println("Current Recharge Balance: Rs." + rechargeBalance);
    }
}

public class MobileRechargeApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mobile Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Operator: ");
        String operator = sc.nextLine();

        MobileRecharge recharge = new MobileRecharge(number, operator);

        System.out.print("Enter Recharge Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Validity in Days: ");
        int days = sc.nextInt();

        recharge.recharge(amount, days);

        recharge.displayBalance();

        sc.close();
    }
}