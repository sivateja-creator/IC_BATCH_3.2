package payment;

import util.InputUtil;

public class UpiPayment extends Payment {

    @Override
    public void processPayment(double amount) {
        String upiId = InputUtil.readNonEmpty("Customer UPI ID (example: name@upi): ");
        System.out.printf("Payment request of Rs. %.2f sent to %s ...%n", amount, upiId);
        System.out.println("UPI payment successful (simulated).");
    }

    @Override
    public String getMode() {
        return "UPI";
    }
}
