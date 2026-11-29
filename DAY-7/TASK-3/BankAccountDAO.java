import java.sql.*;

public class BankAccountDAO {

    public void insertAccount(BankAccount account, String accountType) throws Exception {
        String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, account.getBalance());

            ps.executeUpdate();
            System.out.println("Account created successfully!");
        }
    }

    public void searchAccount(int id) throws Exception {
        String query = "SELECT * FROM bank_accounts WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    displayAccount(rs);
                } else {
                    System.out.println("Account not found!");
                }
            }
        }
    }

    public void deposit(int id, double amount) throws Exception {
        if (amount <= 0) {
            System.out.println("Enter a valid amount!");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Deposit successful!");
                searchAccount(id);
            } else {
                System.out.println("Account not found!");
            }
        }
    }

    public void withdraw(int id, double amount) throws Exception {
        if (amount <= 0) {
            System.out.println("Enter a valid amount!");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setInt(2, id);
            ps.setDouble(3, amount);

            if (ps.executeUpdate() > 0) {
                System.out.println("Withdrawal successful!");
                searchAccount(id);
            } else {
                System.out.println("Account not found or insufficient balance!");
            }
        }
    }

    private void displayAccount(ResultSet rs) throws Exception {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account ID: " + rs.getInt("accountId"));
        System.out.println("Customer Name: " + rs.getString("customerName"));
        System.out.println("Account Type: " + rs.getString("accountType"));
        System.out.println("Balance: " + rs.getDouble("balance"));

        String type = rs.getString("accountType");
        double balance = rs.getDouble("balance");

        if (type.equalsIgnoreCase("Savings")) {
            SavingsAccount account = new SavingsAccount(
                rs.getInt("accountId"), rs.getString("customerName"), balance
            );
            System.out.println("Interest: " + account.calculateInterest());
        } else {
            CurrentAccount account = new CurrentAccount(
                rs.getInt("accountId"), rs.getString("customerName"), balance
            );
            System.out.println("Interest: " + account.calculateInterest());
        }
    }
}