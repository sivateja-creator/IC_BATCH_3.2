import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class OrderOperations {
    private LinkedHashMap<Integer, Order> orders;
    private LinkedList<Order> pendingOrders;
    private OrderDAO dao;

    public OrderOperations() throws Exception {
        dao = new OrderDAO();
        orders = dao.getAllOrders();
        pendingOrders = new LinkedList<>();

        for (Order order : orders.values()) {
            if (order.getOrderStatus().equalsIgnoreCase("Pending")) {
                pendingOrders.add(order);
            }
        }
    }

    public void displayAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        for (Map.Entry<Integer, Order> entry : orders.entrySet()) {
            entry.getValue().display();
        }
    }

    public void displayPendingOrders() {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders!");
            return;
        }

        System.out.println("\n--- Pending Orders ---");

        for (Order order : pendingOrders) {
            order.display();
        }
    }

    public void addOrder(Order order) throws Exception {
        dao.insertOrder(order);
        orders.put(order.getOrderId(), order);

        if (order.getOrderStatus().equalsIgnoreCase("Pending")) {
            pendingOrders.add(order);
        }
    }

    public void processFirstOrder() throws Exception {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders to process!");
            return;
        }

        Order order = pendingOrders.getFirst();

        if (dao.updateOrderStatus(order.getOrderId(), "Processed")) {
            pendingOrders.removeFirst();
            order.setOrderStatus("Processed");

            System.out.println("Order processed successfully!");
            System.out.println("Processed Order ID: " + order.getOrderId());
        } else {
            System.out.println("Order processing failed!");
        }
    }

    public void deleteOrder(int id) throws Exception {
        Order order = orders.get(id);

        if (order != null) {
            if (dao.deleteOrder(id)) {
                orders.remove(id);
                pendingOrders.remove(order);
                System.out.println("Order deleted successfully!");
            }
        } else {
            System.out.println("Order not found!");
        }
    }

    public void displayRemainingPendingOrders() {
        System.out.println("\n--- Remaining Pending Orders ---");
        displayPendingOrders();
    }
}