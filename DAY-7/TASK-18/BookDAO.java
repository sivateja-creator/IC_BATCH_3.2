import java.sql.*;
import java.util.ArrayList;

public class BookDAO {

    public ArrayList<Book> getAllBooks() throws Exception {
        ArrayList<Book> books = new ArrayList<>();

        String query = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("available_copies")
                );

                books.add(book);
            }
        }

        return books;
    }

    public void insertBook(Book book) throws Exception {
        String query = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getCategory());
            ps.setInt(5, book.getAvailableCopies());

            ps.executeUpdate();
            System.out.println("Book inserted successfully!");
        }
    }

    public boolean updateCopies(int id, int copies) throws Exception {
        String query = "UPDATE books SET available_copies = ? WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, copies);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteBook(int id) throws Exception {
        String query = "DELETE FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}