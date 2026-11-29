import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            ProductOperations operations = new ProductOperations();

            while (true) {
                System.out.println("\n--- Product Price Management ---");
                System.out.println("1. Display All Products");
                System.out.println("2. Search Product Price");
                System.out.println("3. Display Products Above Rs. 5000");
                System.out.println("4. Update Product Price");
                System.out.println("5. Display Final Product List");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        operations.displayAllProducts();
                        break;

                    case 2:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        operations.searchProductPrice(id);
                        break;

                    case 3:
                        operations.displayExpensiveProducts();
                        break;

                    case 4:
                        System.out.print("Enter Product ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double price = sc.nextDouble();

                        if (price < 0) {
                            System.out.println("Price cannot be negative!");
                        } else {
                            operations.updateProductPrice(id, price);
                        }
                        break;

                    case 5:
                        operations.displayFinalProducts();
                        break;

                    case 6:
                        System.out.println("Product Management Closed!");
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