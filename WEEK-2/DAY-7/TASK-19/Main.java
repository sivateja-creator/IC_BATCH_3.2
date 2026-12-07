import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            OrderOperations operations = new OrderOperations();

            while (true) {
                System.out.println("\n--- Online Order Management ---");
                System.out.println("1. Display All Orders");
                System.out.println("2. Display Pending Orders");
                System.out.println("3. Add New Order");
                System.out.println("4. Process First Pending Order");
                System.out.println("5. Display Remaining Pending Orders");
                System.out.println("6. Delete Order");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        operations.displayAllOrders();
                        break;

                    case 2:
                        operations.displayPendingOrders();
                        break;

                    case 3:
                        System.out.print("Enter Order ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customer = sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String product = sc.nextLine();

                        System.out.print("Enter Total Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        if (amount < 0) {
                            System.out.println("Amount cannot be negative!");
                            break;
                        }

                        System.out.print("Enter Order Status: ");
                        String status = sc.nextLine();

                        Order order = new Order(id, customer, product, amount, status);
                        operations.addOrder(order);
                        break;

                    case 4:
                        operations.processFirstOrder();
                        break;

                    case 5:
                        operations.displayRemainingPendingOrders();
                        break;

                    case 6:
                        System.out.print("Enter Order ID to Delete: ");
                        id = sc.nextInt();
                        operations.deleteOrder(id);
                        break;

                    case 7:
                        System.out.println("Order Management Closed!");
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