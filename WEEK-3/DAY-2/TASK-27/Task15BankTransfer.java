import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class Task15BankTransfer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("bank_db");

        if (con == null)
            return;

        try {

            System.out.println("===== BANK MONEY TRANSFER =====");

            System.out.print("Enter Sender Account Number: ");
            String sender = sc.nextLine();

            System.out.print("Enter Receiver Account Number: ");
            String receiver = sc.nextLine();

            System.out.print("Enter Transfer Amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            if (sender.equals(receiver)) {
                System.out.println("Sender and Receiver Cannot Be Same!");
                return;
            }

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Invalid Transfer Amount!");
                return;
            }

            con.setAutoCommit(false);

            try {

                String sql = "SELECT balance FROM accounts WHERE account_number IN (?, ?) FOR UPDATE";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, sender);
                ps.setString(2, receiver);

                ResultSet rs = ps.executeQuery();

                boolean senderFound = false;
                boolean receiverFound = false;

                BigDecimal senderBalance = BigDecimal.ZERO;

                while (rs.next()) {

                    String accountNumber = rs.getString("account_number");

                    if (accountNumber.equals(sender)) {
                        senderFound = true;
                        senderBalance = rs.getBigDecimal("balance");
                    }

                    if (accountNumber.equals(receiver)) {
                        receiverFound = true;
                    }
                }

                rs.close();
                ps.close();

                if (!senderFound || !receiverFound) {
                    throw new Exception("Sender or Receiver Account Not Found!");
                }

                if (senderBalance.compareTo(amount) < 0) {
                    throw new Exception("Insufficient Balance!");
                }

                // Deduct money from sender

                sql = "UPDATE accounts SET balance = balance - ? WHERE account_number=? AND balance >= ?";

                ps = con.prepareStatement(sql);

                ps.setBigDecimal(1, amount);
                ps.setString(2, sender);
                ps.setBigDecimal(3, amount);

                int senderRows = ps.executeUpdate();

                ps.close();

                if (senderRows != 1) {
                    throw new Exception("Sender Balance Update Failed!");
                }

                // Add money to receiver

                sql = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";

                ps = con.prepareStatement(sql);

                ps.setBigDecimal(1, amount);
                ps.setString(2, receiver);

                int receiverRows = ps.executeUpdate();

                ps.close();

                if (receiverRows != 1) {
                    throw new Exception("Receiver Balance Update Failed!");
                }

                // Commit Transaction

                con.commit();

                System.out.println("\nMoney Transferred Successfully!");
                System.out.println("Transferred Amount: ₹" + amount);

            } catch (Exception e) {

                con.rollback();

                System.out.println("\nTransaction Failed!");
                System.out.println("Reason: " + e.getMessage());
                System.out.println("Transaction Rolled Back!");

            } finally {

                con.setAutoCommit(true);
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            try {
                con.rollback();
                con.close();
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

        } finally {
            sc.close();
        }
    }
}