package interfaces;

public interface InventoryOperations {
    void viewAvailableProducts();
    void addStock(int productId, int quantity);
    void viewLowStock();
    void viewByCategory(String category);
    void viewStockMap();
    void viewStockHistory();
}
