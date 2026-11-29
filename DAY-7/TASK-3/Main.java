import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        try {
            while (true) {
                System.out.println("\n--- Banking System ---");
                System.out.println("1. Create Savings Account");
                System.out.println("2. Create Current Account");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit");
                System.out.println("5. Withdraw");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                    case 2:
                        System.out.print("Enter Account ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        if (balance < 0) {
                            System.out.println("Invalid balance!");
                            break;
                        }

                        BankAccount account;

                        if (choice == 1) {
                            account = new SavingsAccount(id, name, balance);
                            dao.insertAccount(account, "Savings");
                        } else {
                            account = new CurrentAccount(id, name, balance);
                            dao.insertAccount(account, "Current");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Account ID: ");
                        id = sc.nextInt();
                        dao.searchAccount(id);
                        break;

                    case 4:
                        System.out.print("Enter Account ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter Deposit Amount: ");
                        double deposit = sc.nextDouble();

                        dao.deposit(id, deposit);
                        break;

                    case 5:
                        System.out.print("Enter Account ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdrawal = sc.nextDouble();

                        dao.withdraw(id, withdrawal);
                        break;

                    case 6:
                        System.out.println("Thank you for using Banking System!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}