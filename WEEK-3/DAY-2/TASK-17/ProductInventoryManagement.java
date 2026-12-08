import java.util.*;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

public class ProductInventoryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Product> inventory = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== PRODUCT INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock Quantity");
            System.out.println("3. Search Product");
            System.out.println("4. Display Low Stock Products");
            System.out.println("5. Calculate Total Inventory Value");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (inventory.containsKey(id)) {
                        System.out.println("Product ID Already Exists!");
                    } else {
                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Product Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Stock Quantity: ");
                        int quantity = sc.nextInt();

                        if (name.trim().isEmpty() || price < 0 || quantity < 0) {
                            System.out.println("Invalid Product Details!");
                        } else {
                            inventory.put(id, new Product(name, price, quantity));
                            System.out.println("Product Added Successfully!");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    if (inventory.containsKey(updateId)) {
                        System.out.print("Enter New Stock Quantity: ");
                        int newQuantity = sc.nextInt();

                        if (newQuantity >= 0) {
                            inventory.get(updateId).quantity = newQuantity;
                            System.out.println("Stock Updated Successfully!");
                        } else {
                            System.out.println("Invalid Quantity!");
                        }
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to Search: ");
                    int searchId = sc.nextInt();

                    if (inventory.containsKey(searchId)) {
                        Product p = inventory.get(searchId);

                        System.out.println("Product ID: " + searchId);
                        System.out.println("Product Name: " + p.name);
                        System.out.println("Product Price: Rs." + p.price);
                        System.out.println("Stock Quantity: " + p.quantity);
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 4:
                    boolean found = false;

                    System.out.println("\n===== LOW STOCK PRODUCTS =====");

                    for (int productId : inventory.keySet()) {
                        Product p = inventory.get(productId);

                        if (p.quantity < 10) {
                            System.out.println("ID: " + productId);
                            System.out.println("Name: " + p.name);
                            System.out.println("Quantity: " + p.quantity);
                            System.out.println("--------------------");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Low Stock Products!");
                    }
                    break;

                case 5:
                    double totalValue = 0;

                    for (Product p : inventory.values()) {
                        totalValue += p.price * p.quantity;
                    }

                    System.out.println("Total Inventory Value: Rs." + totalValue);
                    break;

                case 6:
                    if (inventory.isEmpty()) {
                        System.out.println("No Products Available!");
                    } else {
                        System.out.println("\n===== ALL PRODUCTS =====");

                        for (int productId : inventory.keySet()) {
                            Product p = inventory.get(productId);

                            System.out.println("ID: " + productId);
                            System.out.println("Name: " + p.name);
                            System.out.println("Price: Rs." + p.price);
                            System.out.println("Quantity: " + p.quantity);
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Inventory Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}