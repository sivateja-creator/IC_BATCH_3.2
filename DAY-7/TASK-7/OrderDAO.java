import java.sql.*;

public class OrderDAO {

    public void insertCustomer(Customer customer) throws Exception {
        String query = "INSERT INTO customers VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getEmail());

            ps.executeUpdate();
            System.out.println("Customer inserted successfully!");
        }
    }

    public void insertProduct(Product product) throws Exception {
        String query = "INSERT INTO products VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setDouble(3, product.getPrice());

            ps.executeUpdate();
            System.out.println("Product inserted successfully!");
        }
    }

    public void createOrder(Order order) throws Exception {
        String query = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, order.getOrderId());
            ps.setInt(2, order.getCustomer().getCustomerId());
            ps.setInt(3, order.getProduct().getProductId());
            ps.setInt(4, order.getQuantity());
            ps.setDouble(5, order.getTotalAmount());

            ps.executeUpdate();
            System.out.println("Order created successfully!");
        }
    }

    public void displayOrders() throws Exception {
        String query = "SELECT c.customerName, p.productName, o.quantity, o.totalAmount FROM orders o INNER JOIN customers c ON o.customerId = c.customerId INNER JOIN products p ON o.productId = p.productId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                System.out.println("\nCustomer Name: " + rs.getString("customerName"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
                System.out.println("Total Amount: " + rs.getDouble("totalAmount"));
                System.out.println("---------------------------");
                found = true;
            }

            if (!found) {
                System.out.println("No orders found!");
            }
        }
    }
}