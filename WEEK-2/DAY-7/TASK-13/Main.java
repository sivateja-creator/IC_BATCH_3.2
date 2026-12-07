import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            ProductDAO dao = new ProductDAO();
            HashSet<String> categories = dao.getAllCategories();

            while (true) {
                System.out.println("\n--- Unique Product Category Management ---");
                System.out.println("1. Display All Unique Categories");
                System.out.println("2. Search Category");
                System.out.println("3. Add New Category");
                System.out.println("4. Remove Category");
                System.out.println("5. Display Total Categories");
                System.out.println("6. Add Product");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        if (categories.isEmpty()) {
                            System.out.println("No categories found!");
                        } else {
                            System.out.println("Unique Categories:");
                            for (String category : categories) {
                                System.out.println(category);
                            }
                        }
                        break;

                    case 2:
                        System.out.print("Enter Category: ");
                        String search = sc.nextLine();

                        if (categories.contains(search)) {
                            System.out.println("Category exists!");
                        } else {
                            System.out.println("Category not found!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter New Category: ");
                        String newCategory = sc.nextLine();

                        if (categories.add(newCategory)) {
                            System.out.println("Category added successfully!");
                        } else {
                            System.out.println("Category already exists!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Category to Remove: ");
                        String removeCategory = sc.nextLine();

                        if (categories.remove(removeCategory)) {
                            System.out.println("Category removed successfully!");
                        } else {
                            System.out.println("Category not found!");
                        }
                        break;

                    case 5:
                        System.out.println("Total Unique Categories: " + categories.size());
                        break;

                    case 6:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        if (price < 0) {
                            System.out.println("Invalid price!");
                            break;
                        }

                        Product product = new Product(id, name, category, price);
                        dao.insertProduct(product);
                        categories.add(category);
                        break;

                    case 7:
                        System.out.println("Product Category Management Closed!");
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