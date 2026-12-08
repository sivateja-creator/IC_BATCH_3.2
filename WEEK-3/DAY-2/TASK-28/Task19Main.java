import java.util.*;

public class Task19Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO dao = new BookDAO();

        ArrayList<Book> books = new ArrayList<>();
        HashSet<String> authors = new HashSet<>();
        HashMap<Integer, Book> bookMap = new HashMap<>();

        int choice;

        try {

            books = dao.getAllBooks();

            do {

                authors.clear();
                bookMap.clear();

                for (Book b : books) {
                    authors.add(b.getAuthor());
                    bookMap.put(b.getBookId(), b);
                }

                System.out.println("\n===== LIBRARY MANAGEMENT =====");
                System.out.println("1. Display All Books");
                System.out.println("2. Display Unique Authors");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Insert New Book");
                System.out.println("5. Update Book Availability");
                System.out.println("6. Delete Book");
                System.out.println("7. Search Books by Author");
                System.out.println("8. Refresh Collections");
                System.out.println("9. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        for (Book b : books) {
                            b.display();
                        }

                        if (books.isEmpty()) {
                            System.out.println("No Books Found!");
                        }

                        break;

                    case 2:

                        System.out.println("\n===== UNIQUE AUTHORS =====");

                        for (String author : authors) {
                            System.out.println(author);
                        }

                        break;

                    case 3:

                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();

                        Book b = bookMap.get(id);

                        if (b != null) {
                            b.display();
                        } else {
                            System.out.println("Book Not Found!");
                        }

                        break;

                    case 4:

                        System.out.print("Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Available Copies: ");
                        int copies = sc.nextInt();

                        if (price < 0 || copies < 0) {
                            System.out.println("Invalid Book Details!");
                            break;
                        }

                        Book newBook = new Book(name, author, price, copies);

                        dao.insertBook(newBook);

                        books = dao.getAllBooks();

                        System.out.println("Collections Updated!");

                        break;

                    case 5:

                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();

                        if (!bookMap.containsKey(id)) {
                            System.out.println("Book Not Found!");
                            break;
                        }

                        System.out.print("Enter New Available Copies: ");
                        copies = sc.nextInt();

                        if (copies < 0) {
                            System.out.println("Invalid Copies!");
                            break;
                        }

                        dao.updateAvailability(id, copies);

                        books = dao.getAllBooks();

                        System.out.println("Collections Updated!");

                        break;

                    case 6:

                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();

                        if (!bookMap.containsKey(id)) {
                            System.out.println("Book Not Found!");
                            break;
                        }

                        dao.deleteBook(id);

                        books = dao.getAllBooks();

                        System.out.println("Collections Updated!");

                        break;

                    case 7:

                        System.out.print("Enter Author Name: ");
                        author = sc.nextLine();

                        boolean found = false;

                        for (Book book : books) {

                            if (book.getAuthor().equalsIgnoreCase(author)) {
                                book.display();
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("No Books Found for This Author!");
                        }

                        break;

                    case 8:

                        books = dao.getAllBooks();

                        System.out.println("Collections Refreshed Successfully!");

                        break;

                    case 9:
                        System.out.println("Library System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 9);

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