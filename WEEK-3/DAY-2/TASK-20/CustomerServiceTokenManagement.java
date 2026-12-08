import java.util.*;

public class CustomerServiceTokenManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<Integer> tokens = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== CUSTOMER SERVICE TOKEN MANAGEMENT =====");
            System.out.println("1. Add Customer Token");
            System.out.println("2. Process Customer");
            System.out.println("3. Display Next Customer");
            System.out.println("4. Display All Pending Tokens");
            System.out.println("5. Display Total Pending Customers");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer Token: ");
                    int token = sc.nextInt();

                    if (tokens.contains(token)) {
                        System.out.println("Token Already Exists!");
                    } else {
                        tokens.offer(token);
                        System.out.println("Customer Token Added Successfully!");
                    }
                    break;

                case 2:
                    if (tokens.isEmpty()) {
                        System.out.println("No Customers Waiting!");
                    } else {
                        int processedToken = tokens.poll();
                        System.out.println("Customer Processed: " + processedToken);
                    }
                    break;

                case 3:
                    if (tokens.isEmpty()) {
                        System.out.println("No Customers Waiting!");
                    } else {
                        System.out.println("Next Customer Token: " + tokens.peek());
                    }
                    break;

                case 4:
                    if (tokens.isEmpty()) {
                        System.out.println("No Pending Tokens!");
                    } else {
                        System.out.println("\nPending Customer Tokens:");

                        for (int t : tokens) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Total Pending Customers: " + tokens.size());
                    break;

                case 6:
                    System.out.println("Customer Service System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}