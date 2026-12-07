class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        if (!issued) {
            issued = true;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book Already Issued");
        }
    }

    public void returnBook() {
        if (issued) {
            issued = false;
            System.out.println("Book Returned Successfully");
        } else {
            System.out.println("Book Was Not Issued");
        }
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + issued);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Book b = new Book(101, "Java Programming", "James Gosling");

        b.displayBook();

        b.issueBook();

        b.displayBook();

        b.returnBook();

        b.displayBook();
    }
}