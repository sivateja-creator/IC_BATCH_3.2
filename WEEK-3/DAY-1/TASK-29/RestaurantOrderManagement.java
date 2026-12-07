import java.util.ArrayList;
import java.util.Scanner;

class MenuItem {

    private int itemId;
    private String itemName;
    private double price;

    MenuItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    void displayItem() {
        System.out.println(itemId + ". " + itemName + " - Rs." + price);
    }
}

class Customer {

    private int customerId;
    private String customerName;

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
    }
}

class Order {

    private int orderId;
    private Customer customer;
    private ArrayList<MenuItem> orderItems;
    private ArrayList<Integer> quantities;

    Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        orderItems = new ArrayList<>();
        quantities = new ArrayList<>();
    }

    void addItem(MenuItem item, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid Quantity!");
            return;
        }

        orderItems.add(item);
        quantities.add(quantity);

        System.out.println(item.getItemName() + " added to order.");
    }

    double calculateTotal() {

        double total = 0;

        for (int i = 0; i < orderItems.size(); i++) {

            total = total + orderItems.get(i).getPrice() * quantities.get(i);
        }

        return total;
    }

    double calculateDiscount() {

        double total = calculateTotal();

        if (total >= 1000) {
            return total * 0.10;
        }

        return 0;
    }

    double calculateFinalBill() {

        return calculateTotal() - calculateDiscount();
    }

    void displayOrder() {

        System.out.println("\nRESTAURANT BILL");

        System.out.println("Order ID: " + orderId);

        customer.displayCustomer();

        System.out.println("\nOrdered Items:");

        for (int i = 0; i < orderItems.size(); i++) {

            MenuItem item = orderItems.get(i);

            System.out.println(
                    item.getItemName() +
                            " x " + quantities.get(i) +
                            " = Rs." + item.getPrice() * quantities.get(i));
        }

        System.out.println("\nTotal Amount: Rs." + calculateTotal());
        System.out.println("Discount: Rs." + calculateDiscount());
        System.out.println("Final Bill: Rs." + calculateFinalBill());
    }
}

class Restaurant {

    private ArrayList<MenuItem> menuItems;

    Restaurant() {

        menuItems = new ArrayList<>();

        menuItems.add(new MenuItem(1, "Pizza", 300));
        menuItems.add(new MenuItem(2, "Burger", 150));
        menuItems.add(new MenuItem(3, "Biryani", 250));
        menuItems.add(new MenuItem(4, "Sandwich", 120));
        menuItems.add(new MenuItem(5, "Fried Rice", 200));
    }

    void displayMenu() {

        System.out.println("\nRESTAURANT MENU");

        for (MenuItem item : menuItems) {
            item.displayItem();
        }
    }

    MenuItem findItem(int id) {

        for (MenuItem item : menuItems) {

            if (item.getItemId() == id) {
                return item;
            }
        }

        return null;
    }

    void placeOrder(Order order, int itemId, int quantity) {

        MenuItem item = findItem(itemId);

        if (item == null) {
            System.out.println("Item Not Found!");
        } else {
            order.addItem(item, quantity);
        }
    }
}

public class RestaurantOrderManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Restaurant restaurant = new Restaurant();

        System.out.println("RESTAURANT ORDER MANAGEMENT");

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        if (id <= 0 || name.trim().isEmpty()) {
            System.out.println("Invalid Customer Details!");
            sc.close();
            return;
        }

        Customer customer = new Customer(id, name);

        Order order = new Order(101, customer);

        int choice;

        do {

            restaurant.displayMenu();

            System.out.println("\n1. Add Item");
            System.out.println("2. Generate Bill");
            System.out.println("3. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Item ID: ");
                int itemId = sc.nextInt();

                System.out.print("Enter Quantity: ");
                int quantity = sc.nextInt();

                restaurant.placeOrder(order, itemId, quantity);

            } else if (choice == 2) {

                if (order.calculateTotal() == 0) {
                    System.out.println("No Items in Your Order!");
                } else {
                    order.displayOrder();
                }

            } else if (choice == 3) {

                System.out.println("Thank You! Visit Again.");

            } else {

                System.out.println("Invalid Choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}