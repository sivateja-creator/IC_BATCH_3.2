import java.util.ArrayList;
import java.util.HashMap;

public class ProductOperations {
    private ArrayList<Product> products;
    private HashMap<Integer, Double> priceMap;
    private ProductDAO dao;

    public ProductOperations() throws Exception {
        dao = new ProductDAO();
        products = dao.getAllProducts();
        priceMap = new HashMap<>();

        for (Product product : products) {
            priceMap.put(product.getProductId(), product.getPrice());
        }
    }

    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found!");
            return;
        }

        for (Product product : products) {
            product.display();
        }
    }

    public void searchProductPrice(int id) {
        if (priceMap.containsKey(id)) {
            System.out.println("Product ID: " + id);
            System.out.println("Product Price: Rs. " + priceMap.get(id));
        } else {
            System.out.println("Product not found!");
        }
    }

    public void displayExpensiveProducts() {
        boolean found = false;

        for (Product product : products) {
            if (product.getPrice() > 5000) {
                product.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products costing more than Rs. 5000!");
        }
    }

    public void updateProductPrice(int id, double newPrice) throws Exception {
        if (priceMap.containsKey(id)) {
            if (dao.updatePrice(id, newPrice)) {
                for (Product product : products) {
                    if (product.getProductId() == id) {
                        product.setPrice(newPrice);
                        break;
                    }
                }

                priceMap.put(id, newPrice);
                System.out.println("Product price updated successfully!");
            } else {
                System.out.println("Database update failed!");
            }
        } else {
            System.out.println("Product not found!");
        }
    }

    public void displayFinalProducts() {
        System.out.println("\n--- Final Product List ---");
        displayAllProducts();

        System.out.println("Updated HashMap: " + priceMap);
    }
}