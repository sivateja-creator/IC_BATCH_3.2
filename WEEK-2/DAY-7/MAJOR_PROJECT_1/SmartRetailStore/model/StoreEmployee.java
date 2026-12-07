package model;

public class StoreEmployee extends User {

    public StoreEmployee(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("Logged in as STORE EMPLOYEE: " + userName
                + " (can sell, add stock and view reports; cannot delete records)");
    }
}
