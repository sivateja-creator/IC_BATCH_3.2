package interfaces;

/** Abstraction: operations every product module must provide. */
public interface ProductOperations {
    void addProduct();
    void viewProducts();
    void searchProduct(int productId);
    void searchByCategory(String category);
    void updateProduct(int productId);
    void deleteProduct(int productId);
    void viewLowStock();
    void viewCategories();
}
