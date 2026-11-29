package payment;

import util.InputUtil;

public class CardPayment extends Payment {

    @Override
    public void processPayment(double amount) {
        String last4;
        while (true) {
            last4 = InputUtil.readNonEmpty("Last 4 digits of the card: ");
            if (last4.matches("\\d{4}")) {
                break;
            }
            System.out.println("Please enter exactly 4 digits.");
        }
        System.out.printf("Card ending %s charged Rs. %.2f%n", last4, amount);
        System.out.println("Card payment approved (simulated).");
    }

    @Override
    public String getMode() {
        return "Card";
    }
}
