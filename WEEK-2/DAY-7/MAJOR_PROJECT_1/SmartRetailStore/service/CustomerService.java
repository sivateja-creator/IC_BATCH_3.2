package service;

import dao.CustomerDAO;
import interfaces.CustomerOperations;
import model.Customer;
import util.InputUtil;

import java.sql.SQLException;
import java.util.List;

public class CustomerService implements CustomerOperations {

    private final CustomerDAO dao = new CustomerDAO();

    private void printCustomers(List<Customer> list) {
        if (list.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        System.out.println(Customer.HEADER);
        System.out.println("-".repeat(Customer.HEADER.length() + 5));
        for (Customer c : list) {
            System.out.println(c);
        }
    }

    private String readPhone() {
        while (true) {
            String phone = InputUtil.readNonEmpty("Phone (10 digits): ");
            if (phone.matches("\\d{10}")) {
                return phone;
            }
            System.out.println("Phone must contain exactly 10 digits.");
        }
    }

    private String readEmail() {
        while (true) {
            String email = InputUtil.readString("Email (optional): ");
            if (email.isEmpty() || email.contains("@")) {
                return email;
            }
            System.out.println("Please enter a valid email.");
        }
    }

    /** Registers a customer and returns the saved customer (or null if it failed). */
    public Customer registerAndReturn() {
        try {
            String name = InputUtil.readNonEmpty("Customer name: ");
            String phone = readPhone();
            if (dao.getByPhone(phone) != null) {
                System.out.println("This phone number is already registered.");
                return null;
            }
            String email = readEmail();
            String city = InputUtil.readNonEmpty("City: ");
            Customer c = new Customer(0, name, phone, email, city);
            int id = dao.insertCustomer(c);
            c.setCustomerId(id);
            System.out.println("Customer registered with ID " + id);
            return c;
        } catch (SQLException e) {
            System.out.println("Could not register customer: " + e.getMessage());
            return null;
        }
    }

    /** Used by the shopping cart: select an existing customer or register a new one. */
    public Customer selectCustomer() {
        int id = InputUtil.readInt("Enter customer ID (0 to register a new customer): ");
        if (id == 0) {
            return registerAndReturn();
        }
        try {
            Customer c = dao.getById(id);
            if (c == null) {
                System.out.println("No customer found with ID " + id);
            }
            return c;
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void registerCustomer() {
        registerAndReturn();
    }

    @Override
    public void viewCustomers() {
        try {
            printCustomers(dao.getAllCustomers());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    @Override
    public void searchCustomerById(int customerId) {
        try {
            Customer c = dao.getById(customerId);
            printCustomers(c == null ? List.of() : List.of(c));
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    @Override
    public void searchCustomerByPhone(String phone) {
        try {
            Customer c = dao.getByPhone(phone);
            printCustomers(c == null ? List.of() : List.of(c));
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    @Override
    public void updateCustomer(int customerId) {
        try {
            Customer c = dao.getById(customerId);
            if (c == null) {
                System.out.println("No customer found with ID " + customerId);
                return;
            }
            System.out.println("Press Enter to keep the current value.");
            String name = InputUtil.readString("Name [" + c.getCustomerName() + "]: ");
            String phone = InputUtil.readString("Phone [" + c.getPhone() + "]: ");
            String email = InputUtil.readString("Email [" + c.getEmail() + "]: ");
            String city = InputUtil.readString("City [" + c.getCity() + "]: ");

            if (!name.isEmpty()) c.setCustomerName(name);
            if (!phone.isEmpty()) {
                if (!phone.matches("\\d{10}")) {
                    System.out.println("Phone must contain exactly 10 digits. Update cancelled.");
                    return;
                }
                Customer other = dao.getByPhone(phone);
                if (other != null && other.getCustomerId() != customerId) {
                    System.out.println("That phone number belongs to another customer. Update cancelled.");
                    return;
                }
                c.setPhone(phone);
            }
            if (!email.isEmpty()) c.setEmail(email);
            if (!city.isEmpty()) c.setCity(city);

            dao.updateCustomer(c);
            System.out.println("Customer updated.");
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    @Override
    public void deleteCustomer(int customerId) {
        try {
            if (dao.getById(customerId) == null) {
                System.out.println("No customer found with ID " + customerId);
                return;
            }
            if (dao.hasSales(customerId)) {
                System.out.println("Cannot delete: this customer has sales records.");
                return;
            }
            dao.deleteCustomer(customerId);
            System.out.println("Customer deleted.");
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }

    @Override
    public void viewCustomersByCity(String city) {
        try {
            printCustomers(dao.getByCity(city));
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    @Override
    public void showCustomerCount() {
        try {
            System.out.println("Total customers: " + dao.countCustomers());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
