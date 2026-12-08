import java.sql.*;
import java.util.*;

public class BookDAO {

    Connection con = DBConnection.getConnection("library_db");

    public ArrayList<Book> getAllBooks() throws Exception {

        ArrayList<Book> list = new ArrayList<>();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM books");

        while (rs.next()) {

            Book b = new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getInt("available_copies"));

            list.add(b);
        }

        rs.close();
        st.close();

        return list;
    }

    public void insertBook(Book b) throws Exception {

        String sql = "INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, b.getBookName());
        ps.setString(2, b.getAuthor());
        ps.setDouble(3, b.getPrice());
        ps.setInt(4, b.getAvailableCopies());

        ps.executeUpdate();

        System.out.println("Book Inserted Successfully!");

        ps.close();
    }

    public void updateAvailability(int id, int copies) throws Exception {

        String sql = "UPDATE books SET available_copies=? WHERE book_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, copies);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Book Availability Updated!" : "Book Not Found!");

        ps.close();
    }

    public void deleteBook(int id) throws Exception {

        String sql = "DELETE FROM books WHERE book_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Book Deleted Successfully!" : "Book Not Found!");

        ps.close();
    }

    public void close() throws Exception {
        con.close();
    }
}