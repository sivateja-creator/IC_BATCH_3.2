package service;

import dao.InventoryDAO;
import interfaces.InventoryOperations;
import model.Product;
import model.StockHistory;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class InventoryService implements InventoryOperations {

    private final InventoryDAO dao = new InventoryDAO();
    private final ProductService productService;

    public InventoryService(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void viewAvailableProducts() {
        productService.displayAvailableProducts();
    }

    @Override
    public void addStock(int productId, int quantity) {
        Product p = productService.getProduct(productId);
        if (p == null) {
            System.out.println("No product found with ID " + productId);
            return;
        }
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        try {
            dao.addStock(productId, quantity);
            productService.loadProducts();       // synchronize collections
            Product updated = productService.getProduct(productId);
            System.out.println("Stock added. " + updated.getProductName() + " now has "
                    + updated.getStockQuantity() + " units.");
        } catch (SQLException e) {
            System.out.println("Could not add stock: " + e.getMessage());
        }
    }

    @Override
    public void viewLowStock() {
        productService.viewLowStock();
    }

    @Override
    public void viewByCategory(String category) {
        productService.searchByCategory(category);
    }

    @Override
    public void viewStockMap() {
        System.out.println("Stock quantities (TreeMap, sorted by product ID):");
        System.out.printf("%-5s %-26s %6s%n", "ID", "Product", "Stock");
        for (Map.Entry<Integer, Integer> e : productService.getStockMap().entrySet()) {
            Product p = productService.getProduct(e.getKey());
            System.out.printf("%-5d %-26s %6d%n", e.getKey(), p == null ? "?" : p.getProductName(), e.getValue());
        }
    }

    @Override
    public void viewStockHistory() {
        try {
            List<StockHistory> list = dao.getStockHistory();
            if (list.isEmpty()) {
                System.out.println("No stock history found.");
                return;
            }
            System.out.println(StockHistory.HEADER);
            for (StockHistory h : list) {
                System.out.println(h);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
