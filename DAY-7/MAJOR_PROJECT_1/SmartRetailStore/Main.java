import model.Admin;
import model.StoreEmployee;
import model.User;
import service.BillingService;
import service.CartService;
import service.CustomerService;
import service.InventoryService;
import service.ProductService;
import service.ReportService;
import util.DBConnection;
import util.InputUtil;

/** Entry point: only menus live here. All logic is in service classes. */
public class Main {

    private static User user;
    private static ProductService productService;
    private static CustomerService customerService;
    private static CartService cartService;
    private static BillingService billingService;
    private static InventoryService inventoryService;
    private static ReportService reportService;

    public static void main(String[] args) {
        if (!DBConnection.testConnection()) {
            System.out.println("Cannot connect to MySQL. Check the database, user and password in util/DBConnection.java");
            return;
        }
        productService = new ProductService();
        customerService = new CustomerService();
        cartService = new CartService(productService, customerService);
        billingService = new BillingService(productService);
        inventoryService = new InventoryService(productService);
        reportService = new ReportService(productService);

        productService.loadProducts();     // MySQL -> ArrayList, HashMap, HashSet, TreeSet, TreeMap
        chooseRole();

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("================================================");
            System.out.println("        SMART RETAIL STORE MANAGEMENT SYSTEM");
            System.out.println("================================================");
            System.out.println();
            System.out.println("1. Product Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Inventory Management");
            System.out.println("6. Sales History");
            System.out.println("7. Business Reports");
            System.out.println("8. Exit");
            System.out.println();
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: productMenu(); break;
                case 2: customerMenu(); break;
                case 3: cartMenu(); break;
                case 4: billingService.checkout(cartService.getCustomer(), cartService.getCart()); break;
                case 5: inventoryMenu(); break;
                case 6: salesMenu(); break;
                case 7: reportMenu(); break;
                case 8: running = false; System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid choice. Please enter a number from 1 to 8.");
            }
        }
    }

    /** Inheritance + polymorphism: Admin and StoreEmployee are used through the User type. */
    private static void chooseRole() {
        System.out.println("Select role: 1. Admin   2. Store Employee");
        int role = InputUtil.readInt("Choice: ");
        String name = InputUtil.readNonEmpty("Your name: ");
        user = (role == 1) ? new Admin(1, name) : new StoreEmployee(2, name);
        user.displayRole();
    }

    private static boolean adminOnly() {
        if (!user.canDelete()) {
            System.out.println("Access denied: only Admin can delete records.");
            return false;
        }
        return true;
    }

    // ---------------------------------------------------------------- Product
    private static void productMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== PRODUCT MANAGEMENT ==========");
            System.out.println();
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Products by Category");
            System.out.println("7. Display Low Stock Products");
            System.out.println("8. Back to Main Menu");
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: productService.addProduct(); break;
                case 2: productService.viewProducts(); break;
                case 3:
                    System.out.println("Search by: 1. Product ID   2. Category");
                    if (InputUtil.readInt("Choice: ") == 1) {
                        productService.searchProduct(InputUtil.readInt("Enter product ID: "));
                    } else {
                        productService.searchByCategory(InputUtil.readNonEmpty("Enter category: "));
                    }
                    break;
                case 4: productService.updateProduct(InputUtil.readInt("Enter product ID: ")); break;
                case 5:
                    if (adminOnly()) {
                        productService.deleteProduct(InputUtil.readInt("Enter product ID: "));
                    }
                    break;
                case 6:
                    productService.viewCategories();
                    productService.searchByCategory(InputUtil.readNonEmpty("Enter category: "));
                    break;
                case 7: productService.viewLowStock(); break;
                case 8: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // --------------------------------------------------------------- Customer
    private static void customerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== CUSTOMER MANAGEMENT ==========");
            System.out.println();
            System.out.println("1. Register Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Search Customer by Phone");
            System.out.println("5. Update Customer");
            System.out.println("6. Delete Customer");
            System.out.println("7. Display Customers by City");
            System.out.println("8. Total Number of Customers");
            System.out.println("9. Back to Main Menu");
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: customerService.registerCustomer(); break;
                case 2: customerService.viewCustomers(); break;
                case 3: customerService.searchCustomerById(InputUtil.readInt("Enter customer ID: ")); break;
                case 4: customerService.searchCustomerByPhone(InputUtil.readNonEmpty("Enter phone: ")); break;
                case 5: customerService.updateCustomer(InputUtil.readInt("Enter customer ID: ")); break;
                case 6:
                    if (adminOnly()) {
                        customerService.deleteCustomer(InputUtil.readInt("Enter customer ID: "));
                    }
                    break;
                case 7: customerService.viewCustomersByCity(InputUtil.readNonEmpty("Enter city: ")); break;
                case 8: customerService.showCustomerCount(); break;
                case 9: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------------------------------------------------------- Cart
    private static void cartMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== SHOPPING CART ==========");
            System.out.println();
            System.out.println("1. Select Customer");
            System.out.println("2. View Products");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Update Cart Quantity");
            System.out.println("6. Remove Cart Item");
            System.out.println("7. Calculate Total");
            System.out.println("8. Checkout");
            System.out.println("9. Back to Main Menu");
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: cartService.selectCustomer(); break;
                case 2: cartService.viewProducts(); break;
                case 3: cartService.addProductToCart(); break;
                case 4: cartService.viewCart(); break;
                case 5: cartService.updateQuantity(); break;
                case 6: cartService.removeItem(); break;
                case 7: cartService.calculateTotal(); break;
                case 8: billingService.checkout(cartService.getCustomer(), cartService.getCart()); break;
                case 9: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // -------------------------------------------------------------- Inventory
    private static void inventoryMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== INVENTORY MANAGEMENT ==========");
            System.out.println();
            System.out.println("1. Display Available Products");
            System.out.println("2. Add Stock");
            System.out.println("3. Display Low Stock Products");
            System.out.println("4. Search Products by Category");
            System.out.println("5. Display Stock Quantities (TreeMap)");
            System.out.println("6. Display Stock History");
            System.out.println("7. Back to Main Menu");
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: inventoryService.viewAvailableProducts(); break;
                case 2:
                    int id = InputUtil.readInt("Enter product ID: ");
                    int qty = InputUtil.readPositiveInt("Quantity to add: ");
                    inventoryService.addStock(id, qty);
                    break;
                case 3: inventoryService.viewLowStock(); break;
                case 4: inventoryService.viewByCategory(InputUtil.readNonEmpty("Enter category: ")); break;
                case 5: inventoryService.viewStockMap(); break;
                case 6: inventoryService.viewStockHistory(); break;
                case 7: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------------------------------------------------ Sales history
    private static void salesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== SALES HISTORY ==========");
            System.out.println();
            System.out.println("1. Display All Sales");
            System.out.println("2. Search Sale by ID");
            System.out.println("3. Customer Purchase History");
            System.out.println("4. Products in a Sale");
            System.out.println("5. Sales by Payment Mode");
            System.out.println("6. Total Revenue");
            System.out.println("7. Average Sale Amount");
            System.out.println("8. Highest-Value Sale");
            System.out.println("9. Number of Sales");
            System.out.println("10. Recent Sales");
            System.out.println("11. Back to Main Menu");
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: billingService.viewAllSales(); break;
                case 2: billingService.searchSale(InputUtil.readInt("Enter sale ID: ")); break;
                case 3: billingService.viewCustomerHistory(InputUtil.readInt("Enter customer ID: ")); break;
                case 4: billingService.viewSaleItems(InputUtil.readInt("Enter sale ID: ")); break;
                case 5: billingService.viewSalesByPaymentMode(InputUtil.readNonEmpty("Enter mode (Cash/UPI/Card): ")); break;
                case 6: billingService.showTotalRevenue(); break;
                case 7: billingService.showAverageSale(); break;
                case 8: billingService.showHighestSale(); break;
                case 9: billingService.showSaleCount(); break;
                case 10: billingService.showRecentSales(5); break;
                case 11: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------------------------------------------------------- Reports
    private static void reportMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== BUSINESS REPORTS ==========");
            System.out.println();
            System.out.println("1. Total Inventory");
            System.out.println("2. Low Stock");
            System.out.println("3. Category Report");
            System.out.println("4. Revenue Report");
            System.out.println("5. Product Sales");
            System.out.println("6. Customer Report");
            System.out.println("7. Payment Report");
            System.out.println("8. Best Sellers");
            System.out.println("9. Recent Transactions");
            System.out.println("10. Stock History");
            System.out.println("11. Back to Main Menu");
            switch (InputUtil.readInt("Enter Your Choice: ")) {
                case 1: reportService.totalInventoryReport(); break;
                case 2: reportService.lowStockReport(); break;
                case 3: reportService.categoryReport(); break;
                case 4: reportService.revenueReport(); break;
                case 5: reportService.productSalesReport(); break;
                case 6: reportService.customerReport(); break;
                case 7: reportService.paymentReport(); break;
                case 8: reportService.bestSellersReport(); break;
                case 9: reportService.recentTransactionsReport(); break;
                case 10: reportService.stockHistoryReport(); break;
                case 11: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
