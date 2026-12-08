import java.util.*;

public class Task18Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductDAO dao = new ProductDAO();

        HashMap<Integer, Product> products = new HashMap<>();

        int choice;

        try {

            products = dao.getAllProducts();

            do {

                System.out.println("\n===== PRODUCT INVENTORY =====");
                System.out.println("1. Display All Products");
                System.out.println("2. Search Product by ID");
                System.out.println("3. Display Low Stock Products");
                System.out.println("4. Update Product Quantity");
                System.out.println("5. Refresh HashMap");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        for (Product p : products.values()) {
                            p.display();
                        }

                        if (products.isEmpty()) {
                            System.out.println("No Products Found!");
                        }

                        break;

                    case 2:

                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        Product p = products.get(id);

                        if (p != null) {
                            p.display();
                        } else {
                            System.out.println("Product Not Found!");
                        }

                        break;

                    case 3:

                        boolean found = false;

                        for (Product product : products.values()) {

                            if (product.getQuantity() < 10) {
                                product.display();
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("No Low Stock Products!");
                        }

                        break;

                    case 4:

                        System.out.print("Enter Product ID: ");
                        id = sc.nextInt();

                        if (!products.containsKey(id)) {
                            System.out.println("Product Not Found!");
                            break;
                        }

                        System.out.print("Enter New Quantity: ");
                        int quantity = sc.nextInt();

                        if (quantity < 0) {
                            System.out.println("Invalid Quantity!");
                            break;
                        }

                        dao.updateQuantity(id, quantity);

                        products = dao.getAllProducts();

                        System.out.println("HashMap Synchronized!");

                        break;

                    case 5:

                        products = dao.getAllProducts();

                        System.out.println("HashMap Refreshed Successfully!");

                        break;

                    case 6:
                        System.out.println("Inventory System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {

            try {
                dao.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            sc.close();
        }
    }
}