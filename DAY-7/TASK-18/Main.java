import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            BookOperations operations = new BookOperations();

            while (true) {
                System.out.println("\n--- Library Book Management ---");
                System.out.println("1. Display All Books");
                System.out.println("2. Display Unique Authors");
                System.out.println("3. Search Book");
                System.out.println("4. Display Books by Category");
                System.out.println("5. Update Available Copies");
                System.out.println("6. Delete Book");
                System.out.println("7. Add New Book");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        operations.displayAllBooks();
                        break;

                    case 2:
                        operations.displayAuthors();
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        operations.searchBook(id);
                        break;

                    case 4:
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        operations.displayByCategory(category);
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Available Copies: ");
                        int copies = sc.nextInt();

                        operations.updateCopies(id, copies);
                        break;

                    case 6:
                        System.out.print("Enter Book ID to Delete: ");
                        id = sc.nextInt();

                        operations.deleteBook(id);
                        break;

                    case 7:
                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Category: ");
                        category = sc.nextLine();

                        System.out.print("Enter Available Copies: ");
                        copies = sc.nextInt();

                        if (copies < 0) {
                            System.out.println("Copies cannot be negative!");
                        } else {
                            Book book = new Book(id, name, author, category, copies);
                            operations.addBook(book);
                        }
                        break;

                    case 8:
                        System.out.println("Library Management Closed!");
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