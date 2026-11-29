package interfaces;

import model.Customer;
import model.ShoppingCart;

public interface SalesOperations {
    /** Runs billing for the cart. Returns the new sale ID, or -1 if checkout failed. */
    int checkout(Customer customer, ShoppingCart cart);
    void viewAllSales();
    void searchSale(int saleId);
    void viewCustomerHistory(int customerId);
    void viewSaleItems(int saleId);
    void viewSalesByPaymentMode(String paymentMode);
    void showTotalRevenue();
    void showAverageSale();
    void showHighestSale();
    void showSaleCount();
    void showRecentSales(int count);
}
