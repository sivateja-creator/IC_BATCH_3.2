import java.util.Scanner;

class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean available;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Availability: " + (available ? "Available" : "Issued"));
    }
}

class Member {

    private int memberId;
    private String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
    }
}

class Library {

    private Book[] books;
    private int bookCount;

    Library(int size) {
        books = new Book[size];
        bookCount = 0;
    }

    void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("Library is Full!");
        }
    }

    Book findBook(int bookId) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId() == bookId) {
                return books[i];
            }
        }
        return null;
    }

    void borrowBook(Member member, int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book Not Found!");
        } else if (!book.isAvailable()) {
            System.out.println("Book Already Issued!");
        } else {
            book.setAvailable(false);
            System.out.println(member.getMemberName() + " borrowed " + book.getBookName());
        }
    }

    void returnBook(Member member, int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book Not Found!");
        } else if (book.isAvailable()) {
            System.out.println("This Book Was Not Issued!");
        } else {
            book.setAvailable(true);
            System.out.println(member.getMemberName() + " returned " + book.getBookName());
        }
    }

    void displayBooks() {

        System.out.println("\nLIBRARY BOOK DETAILS");

        for (int i = 0; i < bookCount; i++) {
            System.out.println();
            books[i].displayBook();
        }
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library(5);

        library.addBook(new Book(101, "Java Programming", "James Gosling"));
        library.addBook(new Book(102, "Python Basics", "Guido van Rossum"));
        library.addBook(new Book(103, "Data Structures", "Mark Allen"));

        System.out.println("LIBRARY MANAGEMENT SYSTEM");

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();

        Member member = new Member(id, name);

        int choice;

        do {

            System.out.println("\n1. Display Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Member Details");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                library.displayBooks();

            } else if (choice == 2) {

                System.out.print("Enter Book ID: ");
                int bookId = sc.nextInt();

                library.borrowBook(member, bookId);

            } else if (choice == 3) {

                System.out.print("Enter Book ID: ");
                int bookId = sc.nextInt();

                library.returnBook(member, bookId);

            } else if (choice == 4) {

                member.displayMember();

            } else if (choice == 5) {

                System.out.println("Thank You for Visiting the Library!");

            } else {

                System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}