package service;

import exception.InsufficientStockException;
import model.CartItem;
import model.Customer;
import model.Product;
import model.ShoppingCart;
import util.InputUtil;

/** Shopping cart module (the cart itself is a LinkedList inside ShoppingCart). */
public class CartService {

    private final ProductService productService;
    private final CustomerService customerService;
    private final ShoppingCart cart = new ShoppingCart();
    private Customer customer;

    public CartService(ProductService productService, CustomerService customerService) {
        this.productService = productService;
        this.customerService = customerService;
    }

    public ShoppingCart getCart() { return cart; }
    public Customer getCustomer() { return customer; }

    public void selectCustomer() {
        Customer c = customerService.selectCustomer();
        if (c != null) {
            customer = c;
            System.out.println("Customer selected: " + c.getCustomerName() + " (ID " + c.getCustomerId() + ")");
        }
    }

    public void viewProducts() {
        productService.displayAvailableProducts();
    }

    private void checkAvailability(Product p, int extraQty) throws InsufficientStockException {
        CartItem existing = cart.findItem(p.getProductId());
        int already = (existing == null) ? 0 : existing.getQuantity();
        int free = p.getStockQuantity() - already;
        if (extraQty > free) {
            throw new InsufficientStockException("Insufficient stock for " + p.getProductName()
                    + ". You can add at most " + Math.max(free, 0) + " more unit(s).");
        }
    }

    public void addProductToCart() {
        if (customer == null) {
            System.out.println("Please select a customer first (option 1).");
            return;
        }
        int id = InputUtil.readInt("Enter product ID: ");
        Product p = productService.getProduct(id);
        if (p == null) {
            System.out.println("No product found with ID " + id);
            return;
        }
        int qty = InputUtil.readPositiveInt("Enter quantity: ");
        try {
            checkAvailability(p, qty);
            cart.addItem(new CartItem(p, qty));
            System.out.println(qty + " x " + p.getProductName() + " added to cart.");
        } catch (InsufficientStockException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void printCart(ShoppingCart cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        String header = String.format("%-5s %-26s %10s %5s %12s", "ID", "Product", "Price", "Qty", "Subtotal");
        System.out.println(header);
        System.out.println("-".repeat(header.length()));
        for (CartItem ci : cart.getItems()) {
            System.out.println(ci);
        }
        System.out.println("-".repeat(header.length()));
        System.out.printf("%-49s %12.2f%n", "TOTAL", cart.getTotal());
    }

    public void viewCart() {
        if (customer != null) {
            System.out.println("Customer: " + customer.getCustomerName());
        }
        printCart(cart);
    }

    public void updateQuantity() {
        int id = InputUtil.readInt("Enter product ID in the cart: ");
        CartItem item = cart.findItem(id);
        if (item == null) {
            System.out.println("That product is not in the cart.");
            return;
        }
        System.out.println("1. Increase quantity   2. Decrease quantity");
        int choice = InputUtil.readInt("Choice: ");
        int n = InputUtil.readPositiveInt("By how many units: ");
        if (choice == 1) {
            try {
                checkAvailability(item.getProduct(), n);
                item.setQuantity(item.getQuantity() + n);
                System.out.println("Quantity is now " + item.getQuantity());
            } catch (InsufficientStockException e) {
                System.out.println(e.getMessage());
            }
        } else if (choice == 2) {
            int newQty = item.getQuantity() - n;
            if (newQty <= 0) {
                cart.removeItem(id);
                System.out.println("Quantity reached zero. Item removed from the cart.");
            } else {
                item.setQuantity(newQty);
                System.out.println("Quantity is now " + newQty);
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public void removeItem() {
        int id = InputUtil.readInt("Enter product ID to remove: ");
        System.out.println(cart.removeItem(id) ? "Item removed." : "That product is not in the cart.");
    }

    public void calculateTotal() {
        System.out.printf("Cart total: Rs. %.2f%n", cart.getTotal());
    }
}
