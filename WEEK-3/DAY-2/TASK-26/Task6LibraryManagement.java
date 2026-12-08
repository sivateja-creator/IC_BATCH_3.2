import java.sql.*;
import java.util.*;

public class Task6LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("library_db");

        if (con == null)
            return;

        int choice;

        try {
            do {
                System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
                System.out.println("1. Insert Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Update Book");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Available Copies: ");
                        int copies = sc.nextInt();

                        if (price < 0 || copies < 0) {
                            System.out.println("Invalid Details!");
                            break;
                        }

                        String insert = "INSERT INTO books(book_name, author, price, available_copies) VALUES(?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(insert);
                        ps.setString(1, name);
                        ps.setString(2, author);
                        ps.setDouble(3, price);
                        ps.setInt(4, copies);

                        if (ps.executeUpdate() > 0) {
                            System.out.println("Book Inserted Successfully!");
                        }

                        ps.close();
                        break;

                    case 2:
                        displayBooks(con, false);
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();

                        ps = con.prepareStatement(
                                "SELECT * FROM books WHERE book_id=?");
                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            showBook(rs);
                        } else {
                            System.out.println("Book Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        price = sc.nextDouble();

                        System.out.print("Enter New Available Copies: ");
                        copies = sc.nextInt();

                        if (price < 0 || copies < 0) {
                            System.out.println("Invalid Details!");
                            break;
                        }

                        ps = con.prepareStatement(
                                "UPDATE books SET price=?, available_copies=? WHERE book_id=?");

                        ps.setDouble(1, price);
                        ps.setInt(2, copies);
                        ps.setInt(3, id);

                        int rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Book Updated Successfully!" : "Book Not Found!");

                        ps.close();
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();

                        ps = con.prepareStatement(
                                "DELETE FROM books WHERE book_id=?");
                        ps.setInt(1, id);

                        rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Book Deleted Successfully!" : "Book Not Found!");

                        ps.close();
                        break;

                    case 6:
                        displayBooks(con, true);
                        break;

                    case 7:
                        System.out.println("Library System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    static void displayBooks(Connection con, boolean available) throws Exception {

        String sql = available ? "SELECT * FROM books WHERE available_copies > 0" : "SELECT * FROM books";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        boolean found = false;

        System.out.println("\n===== BOOK RECORDS =====");

        while (rs.next()) {
            found = true;
            showBook(rs);
        }

        if (!found) {
            System.out.println("No Books Found!");
        }

        rs.close();
        st.close();
    }

    static void showBook(ResultSet rs) throws Exception {

        System.out.println("--------------------");
        System.out.println("Book ID: " + rs.getInt("book_id"));
        System.out.println("Book Name: " + rs.getString("book_name"));
        System.out.println("Author: " + rs.getString("author"));
        System.out.println("Price: " + rs.getDouble("price"));
        System.out.println("Available Copies: " + rs.getInt("available_copies"));
    }
}