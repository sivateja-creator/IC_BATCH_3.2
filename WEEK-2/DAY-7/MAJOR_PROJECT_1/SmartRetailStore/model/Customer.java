package model;

public class Customer {

    public static final String HEADER = String.format("%-5s %-20s %-12s %-28s %s",
            "ID", "Name", "Phone", "Email", "City");

    private int customerId;
    private String customerName;
    private String phone;
    private String email;
    private String city;

    public Customer(int customerId, String customerName, String phone, String email, String city) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phone = phone;
        this.email = email;
        this.city = city;
    }

    public int getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getCity() { return city; }

    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setCity(String city) { this.city = city; }

    @Override
    public String toString() {
        return String.format("%-5d %-20s %-12s %-28s %s",
                customerId, customerName, phone, email, city);
    }
}
