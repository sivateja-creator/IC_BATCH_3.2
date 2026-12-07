package service;

import dao.SalesDAO;
import interfaces.SalesOperations;
import model.CartItem;
import model.Customer;
import model.Sale;
import model.SaleItem;
import model.ShoppingCart;
import payment.CardPayment;
import payment.CashPayment;
import payment.Payment;
import payment.UpiPayment;
import util.InputUtil;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

/** Billing (checkout with payment) and sales history. */
public class BillingService implements SalesOperations {

    private final SalesDAO dao = new SalesDAO();
    private final ProductService productService;
    private LinkedHashMap<Integer, Sale> salesMap = new LinkedHashMap<>();   // sales in insertion order

    public BillingService(ProductService productService) {
        this.productService = productService;
    }

    /** Reloads sales from MySQL into the LinkedHashMap. */
    private void loadSales() {
        try {
            salesMap = dao.getAllSales();
        } catch (SQLException e) {
            System.out.println("Could not load sales: " + e.getMessage());
        }
    }

    private Payment choosePayment() {
        System.out.println("Payment mode: 1. Cash   2. UPI   3. Card   0. Cancel");
        int choice = InputUtil.readInt("Choice: ");
        Payment payment;                         // parent reference
        switch (choice) {
            case 1: payment = new CashPayment(); break;   // child objects
            case 2: payment = new UpiPayment(); break;
            case 3: payment = new CardPayment(); break;
            default: return null;
        }
        return payment;
    }

    @Override
    public int checkout(Customer customer, ShoppingCart cart) {
        if (customer == null) {
            System.out.println("Please select a customer first (Shopping Cart > option 1).");
            return -1;
        }
        if (cart.isEmpty()) {
            System.out.println("Cart is empty. Add products before checkout.");
            return -1;
        }
        CartService.printCart(cart);
        double total = cart.getTotal();
        System.out.printf("Total payable: Rs. %.2f%n", total);

        Payment payment = choosePayment();
        if (payment == null) {
            System.out.println("Checkout cancelled.");
            return -1;
        }
        payment.processPayment(total);           // polymorphism: runs the child's version

        List<CartItem> snapshot = new ArrayList<>(cart.getItems());
        try {
            int saleId = dao.checkout(customer.getCustomerId(), snapshot, payment.getMode(), total);
            productService.loadProducts();       // synchronize collections after DB update
            loadSales();
            printReceipt(saleId, customer, snapshot, total, payment.getMode());
            cart.clear();
            return saleId;
        } catch (SQLException e) {
            System.out.println("Checkout failed. Nothing was saved (transaction rolled back).");
            System.out.println("Reason: " + e.getMessage());
            productService.loadProducts();
            return -1;
        }
    }

    private void printReceipt(int saleId, Customer customer, List<CartItem> items, double total, String mode) {
        String line = "=".repeat(62);
        System.out.println();
        System.out.println(line);
        System.out.println("                 SMART RETAIL STORE - RECEIPT");
        System.out.println(line);
        System.out.println("Sale ID  : " + saleId);
        System.out.println("Date     : " + LocalDate.now());
        System.out.println("Customer : " + customer.getCustomerName() + " (ID " + customer.getCustomerId() + ")");
        System.out.println("-".repeat(62));
        System.out.printf("%-28s %10s %5s %12s%n", "Product", "Price", "Qty", "Subtotal");
        for (CartItem ci : items) {
            System.out.printf("%-28s %10.2f %5d %12.2f%n", ci.getProduct().getProductName(),
                    ci.getProduct().getPrice(), ci.getQuantity(), ci.getSubtotal());
        }
        System.out.println("-".repeat(62));
        System.out.printf("%-44s %12.2f%n", "TOTAL", total);
        System.out.println("Payment mode: " + mode);
        System.out.println("Status      : PAID - stock updated");
        System.out.println(line);
        System.out.println("            Thank you for shopping with us!");
        System.out.println();
    }

    private void printSales(Collection<Sale> sales) {
        if (sales.isEmpty()) {
            System.out.println("No sales found.");
            return;
        }
        System.out.println(Sale.HEADER);
        System.out.println("-".repeat(Sale.HEADER.length() + 5));
        for (Sale s : sales) {
            System.out.println(s);
        }
    }

    @Override
    public void viewAllSales() {
        loadSales();
        printSales(salesMap.values());
    }

    @Override
    public void searchSale(int saleId) {
        loadSales();
        Sale s = salesMap.get(saleId);
        if (s == null) {
            System.out.println("No sale found with ID " + saleId);
            return;
        }
        printSales(List.of(s));
        viewSaleItems(saleId);
    }

    @Override
    public void viewCustomerHistory(int customerId) {
        loadSales();
        List<Sale> history = new ArrayList<>();
        double spent = 0;
        for (Sale s : salesMap.values()) {
            if (s.getCustomerId() == customerId) {
                history.add(s);
                spent += s.getTotalAmount();
            }
        }
        printSales(history);
        if (!history.isEmpty()) {
            System.out.printf("Purchases: %d   Total spent: Rs. %.2f%n", history.size(), spent);
        }
    }

    @Override
    public void viewSaleItems(int saleId) {
        try {
            List<SaleItem> items = dao.getSaleItems(saleId);
            if (items.isEmpty()) {
                System.out.println("No items found for sale " + saleId);
                return;
            }
            System.out.println("Products in sale " + saleId + ":");
            System.out.println(SaleItem.HEADER);
            for (SaleItem si : items) {
                System.out.println(si);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    @Override
    public void viewSalesByPaymentMode(String paymentMode) {
        loadSales();
        List<Sale> result = new ArrayList<>();
        double total = 0;
        for (Sale s : salesMap.values()) {
            if (s.getPaymentMode().equalsIgnoreCase(paymentMode)) {
                result.add(s);
                total += s.getTotalAmount();
            }
        }
        printSales(result);
        if (!result.isEmpty()) {
            System.out.printf("%d sale(s), total Rs. %.2f%n", result.size(), total);
        }
    }

    private double revenue() {
        double sum = 0;
        for (Sale s : salesMap.values()) {
            sum += s.getTotalAmount();
        }
        return sum;
    }

    @Override
    public void showTotalRevenue() {
        loadSales();
        System.out.printf("Total revenue: Rs. %.2f%n", revenue());
    }

    @Override
    public void showAverageSale() {
        loadSales();
        if (salesMap.isEmpty()) {
            System.out.println("No sales yet.");
            return;
        }
        System.out.printf("Average sale amount: Rs. %.2f%n", revenue() / salesMap.size());
    }

    @Override
    public void showHighestSale() {
        loadSales();
        if (salesMap.isEmpty()) {
            System.out.println("No sales yet.");
            return;
        }
        Sale top = Collections.max(salesMap.values(), Comparator.comparingDouble(Sale::getTotalAmount));
        System.out.println("Highest-value sale:");
        printSales(List.of(top));
    }

    @Override
    public void showSaleCount() {
        loadSales();
        System.out.println("Number of sales transactions: " + salesMap.size());
    }

    @Override
    public void showRecentSales(int count) {
        loadSales();
        List<Sale> all = new ArrayList<>(salesMap.values());
        List<Sale> recent = new ArrayList<>(all.subList(Math.max(0, all.size() - count), all.size()));
        Collections.reverse(recent);              // newest first
        System.out.println("Most recent " + recent.size() + " sale(s):");
        printSales(recent);
    }
}
