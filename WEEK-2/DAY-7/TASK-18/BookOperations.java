import java.util.ArrayList;
import java.util.HashSet;

public class BookOperations {
    private ArrayList<Book> books;
    private HashSet<String> authors;
    private BookDAO dao;

    public BookOperations() throws Exception {
        dao = new BookDAO();
        books = dao.getAllBooks();
        authors = new HashSet<>();

        for (Book book : books) {
            authors.add(book.getAuthor());
        }
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        for (Book book : books) {
            book.display();
        }
    }

    public void displayAuthors() {
        if (authors.isEmpty()) {
            System.out.println("No authors found!");
            return;
        }

        System.out.println("Unique Authors:");

        for (String author : authors) {
            System.out.println(author);
        }
    }

    public void searchBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                book.display();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    public void displayByCategory(String category) {
        boolean found = false;

        for (Book book : books) {
            if (book.getCategory().equalsIgnoreCase(category)) {
                book.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found in this category!");
        }
    }

    public void addBook(Book book) throws Exception {
        dao.insertBook(book);
        books.add(book);
        authors.add(book.getAuthor());
    }

    public void updateCopies(int id, int copies) throws Exception {
        if (copies < 0) {
            System.out.println("Copies cannot be negative!");
            return;
        }

        for (Book book : books) {
            if (book.getBookId() == id) {
                if (dao.updateCopies(id, copies)) {
                    book.setAvailableCopies(copies);
                    System.out.println("Available copies updated successfully!");
                }
                return;
            }
        }

        System.out.println("Book not found!");
    }

    public void deleteBook(int id) throws Exception {
        for (Book book : books) {
            if (book.getBookId() == id) {
                if (dao.deleteBook(id)) {
                    books.remove(book);
                    authors.clear();

                    for (Book remainingBook : books) {
                        authors.add(remainingBook.getAuthor());
                    }

                    System.out.println("Book deleted successfully!");
                }
                return;
            }
        }

        System.out.println("Book not found!");
    }
}