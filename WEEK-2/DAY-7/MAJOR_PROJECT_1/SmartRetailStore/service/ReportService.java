package service;

import dao.CustomerDAO;
import dao.InventoryDAO;
import dao.SalesDAO;
import model.Customer;
import model.Product;
import model.Sale;
import model.SaleItem;
import model.StockHistory;

import java.sql.SQLException;
import java.util.*;

/** Business reports: data comes from MySQL (JDBC), processing is done with Java Collections. */
public class ReportService {

    private final ProductService productService;
    private final SalesDAO salesDAO = new SalesDAO();
    private final InventoryDAO inventoryDAO = new InventoryDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();

    public ReportService(ProductService productService) {
        this.productService = productService;
    }

    private void title(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }

    /** 1. Total inventory */
    public void totalInventoryReport() {
        title("TOTAL INVENTORY");
        ProductService.printProducts(productService.getProductList());
        int units = 0;
        double value = 0;
        for (Product p : productService.getProductList()) {
            units += p.getStockQuantity();
            value += p.getStockQuantity() * p.getPrice();
        }
        System.out.printf("Products: %d   Total units: %d   Stock value: Rs. %.2f%n",
                productService.getProductList().size(), units, value);
    }

    /** 2. Low stock */
    public void lowStockReport() {
        title("LOW STOCK REPORT");
        productService.viewLowStock();
    }

    /** 3. Category report */
    public void categoryReport() {
        title("CATEGORY REPORT");
        productService.viewCategories();
        Map<String, Integer> count = new TreeMap<>();
        for (Product p : productService.getProductList()) {
            count.merge(p.getCategory(), 1, Integer::sum);
        }
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            System.out.printf("  %-15s %d product(s)%n", e.getKey(), e.getValue());
        }
    }

    /** 4. Revenue report */
    public void revenueReport() {
        title("REVENUE REPORT");
        try {
            Collection<Sale> sales = salesDAO.getAllSales().values();
            double total = 0;
            for (Sale s : sales) {
                total += s.getTotalAmount();
            }
            System.out.println("Number of sales : " + sales.size());
            System.out.printf("Total revenue   : Rs. %.2f%n", total);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /** Quantity sold per product ID (TreeMap keeps IDs sorted). */
    private TreeMap<Integer, Integer> quantitySold(List<SaleItem> items, Map<Integer, String> names) {
        TreeMap<Integer, Integer> qty = new TreeMap<>();
        for (SaleItem si : items) {
            qty.merge(si.getProductId(), si.getQuantity(), Integer::sum);
            names.put(si.getProductId(), si.getProductName());
        }
        return qty;
    }

    /** 5. Product sales */
    public void productSalesReport() {
        title("PRODUCT-WISE SALES");
        try {
            Map<Integer, String> names = new HashMap<>();
            TreeMap<Integer, Integer> qty = quantitySold(salesDAO.getAllSaleItems(), names);
            System.out.printf("%-5s %-26s %s%n", "ID", "Product", "Qty sold");
            for (Map.Entry<Integer, Integer> e : qty.entrySet()) {
                System.out.printf("%-5d %-26s %d%n", e.getKey(), names.get(e.getKey()), e.getValue());
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /** 6. Customer report */
    public void customerReport() {
        title("CUSTOMER PURCHASE REPORT");
        try {
            Map<Integer, Customer> customers = new TreeMap<>();
            for (Customer c : customerDAO.getAllCustomers()) {
                customers.put(c.getCustomerId(), c);
            }
            Map<Integer, List<Sale>> byCustomer = new TreeMap<>();
            for (Sale s : salesDAO.getAllSales().values()) {
                byCustomer.computeIfAbsent(s.getCustomerId(), k -> new ArrayList<>()).add(s);
            }
            for (Customer c : customers.values()) {
                List<Sale> list = byCustomer.getOrDefault(c.getCustomerId(), new ArrayList<>());
                double spent = 0;
                for (Sale s : list) {
                    spent += s.getTotalAmount();
                }
                System.out.printf("%n%s (ID %d, %s) - %d purchase(s), total Rs. %.2f%n",
                        c.getCustomerName(), c.getCustomerId(), c.getCity(), list.size(), spent);
                for (Sale s : list) {
                    System.out.printf("    Sale %-4d %s  Rs. %10.2f  %s%n",
                            s.getSaleId(), s.getSaleDate(), s.getTotalAmount(), s.getPaymentMode());
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /** 7. Payment report */
    public void paymentReport() {
        title("PAYMENT REPORT");
        try {
            Map<String, Double> totals = new TreeMap<>();
            Map<String, Integer> counts = new TreeMap<>();
            for (Sale s : salesDAO.getAllSales().values()) {
                totals.merge(s.getPaymentMode(), s.getTotalAmount(), Double::sum);
                counts.merge(s.getPaymentMode(), 1, Integer::sum);
            }
            for (String mode : totals.keySet()) {
                System.out.printf("%-6s %3d sale(s)   Rs. %12.2f%n", mode, counts.get(mode), totals.get(mode));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /** 8. Best sellers (top 5 by quantity) */
    public void bestSellersReport() {
        title("BEST SELLERS (TOP 5)");
        try {
            Map<Integer, String> names = new HashMap<>();
            Map<Integer, Integer> qty = quantitySold(salesDAO.getAllSaleItems(), names);
            List<Map.Entry<Integer, Integer>> ranked = new ArrayList<>(qty.entrySet());
            ranked.sort((a, b) -> b.getValue() - a.getValue());
            int rank = 1;
            for (Map.Entry<Integer, Integer> e : ranked) {
                if (rank > 5) break;
                System.out.printf("%d. %-26s %d unit(s) sold%n", rank++, names.get(e.getKey()), e.getValue());
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /** 9. Recent transactions (latest 10) */
    public void recentTransactionsReport() {
        title("RECENT TRANSACTIONS");
        try {
            List<Sale> all = new ArrayList<>(salesDAO.getAllSales().values());
            List<Sale> recent = new ArrayList<>(all.subList(Math.max(0, all.size() - 10), all.size()));
            Collections.reverse(recent);
            System.out.println(Sale.HEADER);
            for (Sale s : recent) {
                System.out.println(s);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /** 10. Stock history grouped by product */
    public void stockHistoryReport() {
        title("STOCK HISTORY (PRODUCT-WISE)");
        try {
            Map<Integer, List<StockHistory>> byProduct = new TreeMap<>();
            for (StockHistory h : inventoryDAO.getStockHistory()) {
                byProduct.computeIfAbsent(h.getProductId(), k -> new ArrayList<>()).add(h);
            }
            System.out.printf("%-5s %-26s %8s %8s %8s %8s%n", "ID", "Product", "Stock-in", "Sold", "Adjust", "Net");
            for (Map.Entry<Integer, List<StockHistory>> e : byProduct.entrySet()) {
                int in = 0, sold = 0, adj = 0;
                for (StockHistory h : e.getValue()) {
                    switch (h.getChangeType()) {
                        case "STOCK_IN": in += h.getQuantity(); break;
                        case "SALE": sold += h.getQuantity(); break;
                        default: adj += h.getQuantity(); break;
                    }
                }
                System.out.printf("%-5d %-26s %8d %8d %8d %8d%n", e.getKey(),
                        e.getValue().get(0).getProductName(), in, sold, adj, in - sold - adj);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
