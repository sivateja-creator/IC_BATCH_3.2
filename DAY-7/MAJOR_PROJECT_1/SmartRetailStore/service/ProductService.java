package service;

import dao.ProductDAO;
import interfaces.ProductOperations;
import model.Product;
import util.InputUtil;

import java.sql.SQLException;
import java.util.*;

/**
 * Product module. MySQL is the permanent storage; the collections below are
 * loaded from MySQL and refreshed (synchronized) after every database change.
 */
public class ProductService implements ProductOperations {

    private static final int LOW_STOCK_LIMIT = 10;
    private static final int RECENT_LIMIT = 5;

    private final ProductDAO dao = new ProductDAO();

    private final List<Product> productList = new ArrayList<>();                 // ArrayList: products from MySQL
    private final Map<Integer, Product> productMap = new HashMap<>();            // HashMap: find product by ID
    private final Set<String> categories = new HashSet<>();                      // HashSet: unique categories
    private final TreeSet<Double> prices = new TreeSet<>();                      // TreeSet: sorted unique prices
    private final LinkedHashSet<Integer> recentlyViewed = new LinkedHashSet<>(); // LinkedHashSet: recently viewed IDs
    private final TreeMap<Integer, Integer> stockMap = new TreeMap<>();          // TreeMap: product ID -> stock

    /** Reads all products from MySQL and rebuilds every collection. */
    public void loadProducts() {
        try {
            List<Product> fresh = dao.getAllProducts();
            productList.clear();
            productMap.clear();
            categories.clear();
            prices.clear();
            stockMap.clear();
            for (Product p : fresh) {
                productList.add(p);
                productMap.put(p.getProductId(), p);
                categories.add(p.getCategory());
                prices.add(p.getPrice());
                stockMap.put(p.getProductId(), p.getStockQuantity());
            }
        } catch (SQLException e) {
            System.out.println("Could not load products: " + e.getMessage());
        }
    }

    public Product getProduct(int productId) { return productMap.get(productId); }
    public List<Product> getProductList() { return productList; }
    public TreeMap<Integer, Integer> getStockMap() { return stockMap; }
    public Set<String> getCategories() { return categories; }

    public static void printProducts(Collection<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.println(Product.HEADER);
        System.out.println("-".repeat(Product.HEADER.length() + 10));
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public void displayAvailableProducts() {
        List<Product> available = new ArrayList<>();
        for (Product p : productList) {
            if (p.getStockQuantity() > 0) {
                available.add(p);
            }
        }
        printProducts(available);
    }

    @Override
    public void addProduct() {
        String name = InputUtil.readNonEmpty("Product name: ");
        String category = InputUtil.readNonEmpty("Category: ");
        double price = InputUtil.readPositiveDouble("Price: ");
        int stock = InputUtil.readNonNegativeInt("Stock quantity: ");
        String supplier = InputUtil.readString("Supplier: ");
        try {
            int id = dao.insertProduct(new Product(0, name, category, price, stock, supplier));
            loadProducts();
            System.out.println("Product added successfully with ID " + id);
        } catch (SQLException e) {
            System.out.println("Could not add product: " + e.getMessage());
        }
    }

    @Override
    public void viewProducts() {
        System.out.println("Sort by: 1. Product ID   2. Price (low to high)   3. Price (high to low)");
        int choice = InputUtil.readInt("Choice: ");
        List<Product> copy = new ArrayList<>(productList);
        if (choice == 2) {
            copy.sort(Comparator.comparingDouble(Product::getPrice));
        } else if (choice == 3) {
            copy.sort(Comparator.comparingDouble(Product::getPrice).reversed());
        }
        printProducts(copy);
        System.out.println("Unique prices (ascending): " + prices);
    }

    @Override
    public void searchProduct(int productId) {
        Product p = productMap.get(productId);          // HashMap lookup
        if (p == null) {
            System.out.println("No product found with ID " + productId);
            return;
        }
        printProducts(List.of(p));
        recentlyViewed.remove(productId);
        recentlyViewed.add(productId);
        if (recentlyViewed.size() > RECENT_LIMIT) {
            Iterator<Integer> it = recentlyViewed.iterator();
            it.next();
            it.remove();
        }
        System.out.println("Recently viewed products (oldest to newest):");
        for (int id : recentlyViewed) {
            Product rp = productMap.get(id);
            if (rp != null) {
                System.out.println("  " + id + " - " + rp.getProductName());
            }
        }
    }

    @Override
    public void searchByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        printProducts(result);
    }

    @Override
    public void updateProduct(int productId) {
        Product p = productMap.get(productId);
        if (p == null) {
            System.out.println("No product found with ID " + productId);
            return;
        }
        System.out.println("Updating: " + p.getProductName());
        System.out.println("1. Update price   2. Update stock quantity");
        int choice = InputUtil.readInt("Choice: ");
        try {
            if (choice == 1) {
                double price = InputUtil.readPositiveDouble("New price: ");
                dao.updatePrice(productId, price);
                System.out.println("Price updated.");
            } else if (choice == 2) {
                int stock = InputUtil.readNonNegativeInt("New stock quantity: ");
                dao.updateStock(productId, stock);
                System.out.println("Stock updated.");
            } else {
                System.out.println("Invalid choice.");
                return;
            }
            loadProducts();
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    @Override
    public void deleteProduct(int productId) {
        Product p = productMap.get(productId);
        if (p == null) {
            System.out.println("No product found with ID " + productId);
            return;
        }
        try {
            if (dao.isReferencedBySales(productId)) {
                System.out.println("Cannot delete: this product is used in sales records.");
                return;
            }
            dao.deleteProduct(productId);
            recentlyViewed.remove(productId);
            loadProducts();
            System.out.println("Product deleted: " + p.getProductName());
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }

    @Override
    public void viewLowStock() {
        List<Product> low = new ArrayList<>();
        for (Product p : productList) {
            if (p.getStockQuantity() < LOW_STOCK_LIMIT) {
                low.add(p);
            }
        }
        System.out.println("LOW STOCK (below " + LOW_STOCK_LIMIT + ")");
        printProducts(low);
    }

    @Override
    public void viewCategories() {
        System.out.println("Unique categories: " + new TreeSet<>(categories));
    }
}
