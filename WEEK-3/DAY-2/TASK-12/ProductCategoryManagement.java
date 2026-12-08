import java.util.*;

public class ProductCategoryManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeSet<String> categories = new TreeSet<>();

        int choice;

        do {
            System.out.println("\n===== PRODUCT CATEGORY MANAGEMENT =====");
            System.out.println("1. Add Category");
            System.out.println("2. Search Category");
            System.out.println("3. Remove Category");
            System.out.println("4. Display All Categories");
            System.out.println("5. Display First and Last Category");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Category Name: ");
                    String category = sc.nextLine().trim();

                    if (category.isEmpty()) {
                        System.out.println("Category Cannot Be Empty!");
                    } else if (categories.add(category)) {
                        System.out.println("Category Added Successfully!");
                    } else {
                        System.out.println("Category Already Exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Category to Search: ");
                    String search = sc.nextLine().trim();

                    if (categories.contains(search)) {
                        System.out.println("Category Found!");
                    } else {
                        System.out.println("Category Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Category to Remove: ");
                    String remove = sc.nextLine().trim();

                    if (categories.remove(remove)) {
                        System.out.println("Category Removed Successfully!");
                    } else {
                        System.out.println("Category Not Found!");
                    }
                    break;

                case 4:
                    if (categories.isEmpty()) {
                        System.out.println("No Categories Available!");
                    } else {
                        System.out.println("\nCategories in Alphabetical Order:");

                        for (String c : categories) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 5:
                    if (categories.isEmpty()) {
                        System.out.println("No Categories Available!");
                    } else {
                        System.out.println("First Category: " + categories.first());
                        System.out.println("Last Category: " + categories.last());
                    }
                    break;

                case 6:
                    System.out.println("Category Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}