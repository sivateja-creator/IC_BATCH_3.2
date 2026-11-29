import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductOperations dao = new ProductDAO();

        try {
            while (true) {
                System.out.println("\n--- Product Inventory Management ---");
                System.out.println("1. Add Product");
                System.out.println("2. View All Products");
                System.out.println("3. Search Product");
                System.out.println("4. Update Product");
                System.out.println("5. Delete Product");
                System.out.println("6. View Low Stock Products");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                    case 4:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Stock Quantity: ");
                        int stock = sc.nextInt();

                        if (price < 0 || stock < 0) {
                            System.out.println("Invalid price or stock quantity!");
                            break;
                        }

                        Product product = new Product(id, name, category, price, stock);

                        if (choice == 1) {
                            dao.addProduct(product);
                        } else {
                            dao.updateProduct(product);
                        }
                        break;

                    case 2:
                        dao.viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter Product ID: ");
                        id = sc.nextInt();
                        dao.searchProduct(id);
                        break;

                    case 5:
                        System.out.print("Enter Product ID: ");
                        id = sc.nextInt();
                        dao.deleteProduct(id);
                        break;

                    case 6:
                        dao.viewLowStockProducts();
                        break;

                    case 7:
                        System.out.println("Program closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}