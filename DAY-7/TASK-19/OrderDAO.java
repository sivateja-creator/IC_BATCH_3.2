import java.sql.*;
import java.util.LinkedHashMap;

public class OrderDAO {

    public LinkedHashMap<Integer, Order> getAllOrders() throws Exception {
        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();

        String query = "SELECT * FROM orders ORDER BY order_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Order order = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orders.put(order.getOrderId(), order);
            }
        }

        return orders;
    }

    public void insertOrder(Order order) throws Exception {
        String query = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, order.getOrderId());
            ps.setString(2, order.getCustomerName());
            ps.setString(3, order.getProductName());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getOrderStatus());

            ps.executeUpdate();
            System.out.println("Order inserted successfully!");
        }
    }

    public boolean updateOrderStatus(int id, String status) throws Exception {
        String query = "UPDATE orders SET order_status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteOrder(int id) throws Exception {
        String query = "DELETE FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}