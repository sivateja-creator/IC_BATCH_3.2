import java.sql.*;
import java.util.TreeMap;

public class CustomerDAO {

    public TreeMap<Integer, Customer> getAllCustomers() throws Exception {
        TreeMap<Integer, Customer> customers = new TreeMap<>();

        String query = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );

                customers.put(customer.getCustomerId(), customer);
            }
        }

        return customers;
    }

    public void insertCustomer(Customer customer) throws Exception {
        String query = "INSERT INTO customers VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getPhoneNumber());
            ps.setString(4, customer.getCity());

            ps.executeUpdate();
            System.out.println("Customer inserted successfully!");
        }
    }

    public boolean updatePhoneNumber(int id, String phone) throws Exception {
        String query = "UPDATE customers SET phone_number = ? WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, phone);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }
}