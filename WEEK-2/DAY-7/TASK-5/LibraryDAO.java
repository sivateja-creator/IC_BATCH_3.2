import java.sql.*;

public class LibraryDAO {

    public void addBook(Book book) throws Exception {
        String query = "INSERT INTO books VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getAvailableCopies());

            ps.executeUpdate();
            System.out.println("Book added successfully!");
        }
    }

    public void displayBooks() throws Exception {
        String query = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                displayBook(rs);
            }
        }
    }

    public void searchBook(int id) throws Exception {
        String query = "SELECT * FROM books WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    displayBook(rs);
                } else {
                    System.out.println("Book not found!");
                }
            }
        }
    }

    public void registerMember(LibraryMember member, String memberType) throws Exception {
        String query = "INSERT INTO members VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, memberType);

            ps.executeUpdate();

            System.out.println("Member registered successfully!");
            System.out.println("Borrowing Limit: " + member.calculateBorrowLimit());
        }
    }

    public void issueBook(int bookId) throws Exception {
        String query = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not found or no copies available!");
            }
        }
    }

    public void returnBook(int bookId) throws Exception {
        String query = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }
        }
    }

    public void displayAvailableBooks() throws Exception {
        String query = "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                displayBook(rs);
                found = true;
            }

            if (!found) {
                System.out.println("No available books!");
            }
        }
    }

    private void displayBook(ResultSet rs) throws Exception {
        System.out.println("\nBook ID: " + rs.getInt("bookId"));
        System.out.println("Book Name: " + rs.getString("bookName"));
        System.out.println("Author: " + rs.getString("author"));
        System.out.println("Available Copies: " + rs.getInt("availableCopies"));
        System.out.println("-------------------------");
    }
}