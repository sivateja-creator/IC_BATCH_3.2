package payment;

/** Polymorphism: every payment mode processes the amount in its own way. */
public abstract class Payment {

    public abstract void processPayment(double amount);

    public abstract String getMode();
}
