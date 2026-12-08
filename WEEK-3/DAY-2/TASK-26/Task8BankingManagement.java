import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class Task8BankingManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("bank_db");

        if (con == null)
            return;

        int choice;

        try {
            do {
                System.out.println("\n===== BANKING TRANSACTION MANAGEMENT =====");
                System.out.println("1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Account Number: ");
                        String number = sc.nextLine();

                        System.out.print("Initial Balance: ");
                        BigDecimal balance = sc.nextBigDecimal();

                        if (balance.compareTo(BigDecimal.ZERO) < 0) {
                            System.out.println("Invalid Balance!");
                            break;
                        }

                        String sql = "INSERT INTO accounts(account_holder, account_number, balance) VALUES(?,?,?)";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setString(1, name);
                        ps.setString(2, number);
                        ps.setBigDecimal(3, balance);

                        try {
                            ps.executeUpdate();
                            System.out.println("Account Created Successfully!");
                        } catch (SQLIntegrityConstraintViolationException e) {
                            System.out.println("Account Number Already Exists!");
                        }

                        ps.close();
                        break;

                    case 2:
                        displayAccounts(con);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        ps = con.prepareStatement(
                                "SELECT * FROM accounts WHERE account_number=?");

                        ps.setString(1, number);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            showAccount(rs);
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        System.out.print("Enter Deposit Amount: ");
                        BigDecimal deposit = sc.nextBigDecimal();

                        if (deposit.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Invalid Deposit Amount!");
                            break;
                        }

                        sql = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";

                        ps = con.prepareStatement(sql);

                        ps.setBigDecimal(1, deposit);
                        ps.setString(2, number);

                        int rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Deposit Successful!" : "Account Not Found!");

                        ps.close();
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        System.out.print("Enter Withdrawal Amount: ");
                        BigDecimal withdraw = sc.nextBigDecimal();

                        if (withdraw.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Invalid Withdrawal Amount!");
                            break;
                        }

                        sql = "UPDATE accounts SET balance = balance - ? WHERE account_number=? AND balance >= ?";

                        ps = con.prepareStatement(sql);

                        ps.setBigDecimal(1, withdraw);
                        ps.setString(2, number);
                        ps.setBigDecimal(3, withdraw);

                        rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Withdrawal Successful!");
                        } else {
                            System.out.println("Account Not Found or Insufficient Balance!");
                        }

                        ps.close();
                        break;

                    case 6:
                        System.out.println("Banking System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    static void displayAccounts(Connection con) throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM accounts");

        boolean found = false;

        System.out.println("\n===== BANK ACCOUNTS =====");

        while (rs.next()) {
            found = true;
            showAccount(rs);
        }

        if (!found) {
            System.out.println("No Accounts Found!");
        }

        rs.close();
        st.close();
    }

    static void showAccount(ResultSet rs) throws Exception {

        System.out.println("--------------------");
        System.out.println("Account ID: " + rs.getInt("account_id"));
        System.out.println("Holder: " + rs.getString("account_holder"));
        System.out.println("Account Number: " + rs.getString("account_number"));
        System.out.println("Balance: " + rs.getBigDecimal("balance"));
    }
}