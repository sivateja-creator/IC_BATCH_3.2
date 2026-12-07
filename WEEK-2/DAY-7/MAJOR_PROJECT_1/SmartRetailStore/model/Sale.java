package model;

import java.time.LocalDate;

public class Sale {

    public static final String HEADER = String.format("%-7s %-9s %-12s %12s  %s",
            "SaleID", "Customer", "Date", "Amount", "Payment");

    private int saleId;
    private int customerId;
    private LocalDate saleDate;
    private double totalAmount;
    private String paymentMode;

    public Sale(int saleId, int customerId, LocalDate saleDate, double totalAmount, String paymentMode) {
        this.saleId = saleId;
        this.customerId = customerId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.paymentMode = paymentMode;
    }

    public int getSaleId() { return saleId; }
    public int getCustomerId() { return customerId; }
    public LocalDate getSaleDate() { return saleDate; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentMode() { return paymentMode; }

    @Override
    public String toString() {
        return String.format("%-7d %-9d %-12s %12.2f  %s",
                saleId, customerId, saleDate, totalAmount, paymentMode);
    }
}
