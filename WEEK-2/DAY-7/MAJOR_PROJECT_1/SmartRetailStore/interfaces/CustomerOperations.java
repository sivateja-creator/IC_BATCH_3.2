package interfaces;

public interface CustomerOperations {
    void registerCustomer();
    void viewCustomers();
    void searchCustomerById(int customerId);
    void searchCustomerByPhone(String phone);
    void updateCustomer(int customerId);
    void deleteCustomer(int customerId);
    void viewCustomersByCity(String city);
    void showCustomerCount();
}
