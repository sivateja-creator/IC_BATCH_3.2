public interface ProductOperations {
    void addProduct(Product product) throws Exception;
    void viewProducts() throws Exception;
    void searchProduct(int productId) throws Exception;
    void updateProduct(Product product) throws Exception;
    void deleteProduct(int productId) throws Exception;
    void viewLowStockProducts() throws Exception;
}