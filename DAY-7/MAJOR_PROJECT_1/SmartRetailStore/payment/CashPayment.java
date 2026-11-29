package payment;

import util.InputUtil;

public class CashPayment extends Payment {

    @Override
    public void processPayment(double amount) {
        double given;
        while (true) {
            given = InputUtil.readPositiveDouble("Cash received from customer: Rs. ");
            if (given >= amount) {
                break;
            }
            System.out.printf("Not enough cash. Bill amount is Rs. %.2f%n", amount);
        }
        System.out.printf("Cash payment successful. Change to return: Rs. %.2f%n", given - amount);
    }

    @Override
    public String getMode() {
        return "Cash";
    }
}
