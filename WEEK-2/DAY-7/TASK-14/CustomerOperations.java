import java.util.Map;
import java.util.TreeMap;

public class CustomerOperations {
    private TreeMap<Integer, Customer> customers;
    private CustomerDAO dao;

    public CustomerOperations() throws Exception {
        dao = new CustomerDAO();
        customers = dao.getAllCustomers();
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found!");
            return;
        }

        for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
            System.out.println("Key: " + entry.getKey());
            entry.getValue().display();
        }
    }

    public void searchCustomer(int id) {
        Customer customer = customers.get(id);

        if (customer != null) {
            customer.display();
        } else {
            System.out.println("Customer not found!");
        }
    }

    public void addCustomer(Customer customer) throws Exception {
        dao.insertCustomer(customer);
        customers.put(customer.getCustomerId(), customer);
    }

    public void updatePhoneNumber(int id, String phone) throws Exception {
        Customer customer = customers.get(id);

        if (customer != null) {
            if (dao.updatePhoneNumber(id, phone)) {
                customer.setPhoneNumber(phone);
                System.out.println("Phone number updated successfully!");
            }
        } else {
            System.out.println("Customer not found!");
        }
    }

    public void displayFirstCustomer() {
        if (!customers.isEmpty()) {
            System.out.println("First Customer ID: " + customers.firstKey());
            customers.get(customers.firstKey()).display();
        } else {
            System.out.println("No customers found!");
        }
    }

    public void displayLastCustomer() {
        if (!customers.isEmpty()) {
            System.out.println("Last Customer ID: " + customers.lastKey());
            customers.get(customers.lastKey()).display();
        } else {
            System.out.println("No customers found!");
        }
    }

    public void displayTotalCustomers() {
        System.out.println("Total Customers: " + customers.size());
    }
}