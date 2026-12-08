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

    double getTotal() {
        return price * quantity;
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Product> cart = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== SHOPPING CART =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. Display Cart");
            System.out.println("5. Calculate Total");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter product price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    if (price <= 0 || quantity <= 0) {
                        System.out.println("Invalid price or quantity!");
                        break;
                    }

                    cart.add(new Product(name, price, quantity));

                    System.out.println("Product Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter product name to remove: ");
                    String removeName = sc.nextLine();

                    boolean removed = false;

                    for (int i = 0; i < cart.size(); i++) {
                        if (cart.get(i).name.equalsIgnoreCase(removeName)) {
                            cart.remove(i);
                            removed = true;
                            break;
                        }
                    }

                    if (removed) {
                        System.out.println("Product Removed Successfully!");
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter product name: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter new quantity: ");
                    int newQuantity = sc.nextInt();

                    boolean updated = false;

                    if (newQuantity <= 0) {
                        System.out.println("Invalid quantity!");
                        break;
                    }

                    for (Product p : cart) {
                        if (p.name.equalsIgnoreCase(updateName)) {
                            p.quantity = newQuantity;
                            updated = true;
                            break;
                        }
                    }

                    if (updated) {
                        System.out.println("Quantity Updated Successfully!");
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 4:
                    if (cart.isEmpty()) {
                        System.out.println("Shopping Cart Is Empty!");
                    } else {
                        System.out.println("\n===== CART DETAILS =====");

                        System.out.println("Name\tPrice\tQuantity\tTotal");

                        for (Product p : cart) {
                            System.out.println(
                                    p.name + "\t" +
                                            p.price + "\t" +
                                            p.quantity + "\t\t" +
                                            p.getTotal());
                        }
                    }
                    break;

                case 5:
                    double total = 0;

                    for (Product p : cart) {
                        total += p.getTotal();
                    }

                    System.out.println("Total Cart Amount: Rs." + total);
                    break;

                case 6:
                    System.out.println("Thank You for Shopping!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}