import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            CustomerOperations operations = new CustomerOperations();

            while (true) {
                System.out.println("\n--- Customer Contact Directory ---");
                System.out.println("1. Display All Customers");
                System.out.println("2. Search Customer");
                System.out.println("3. Display First Customer");
                System.out.println("4. Display Last Customer");
                System.out.println("5. Update Phone Number");
                System.out.println("6. Add Customer");
                System.out.println("7. Display Total Customers");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        operations.displayAllCustomers();
                        break;

                    case 2:
                        System.out.print("Enter Customer ID: ");
                        int id = sc.nextInt();
                        operations.searchCustomer(id);
                        break;

                    case 3:
                        operations.displayFirstCustomer();
                        break;

                    case 4:
                        operations.displayLastCustomer();
                        break;

                    case 5:
                        System.out.print("Enter Customer ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Phone Number: ");
                        String phone = sc.nextLine();

                        operations.updatePhoneNumber(id, phone);
                        break;

                    case 6:
                        System.out.print("Enter Customer ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Phone Number: ");
                        phone = sc.nextLine();

                        System.out.print("Enter City: ");
                        String city = sc.nextLine();

                        Customer customer = new Customer(id, name, phone, city);
                        operations.addCustomer(customer);
                        break;

                    case 7:
                        operations.displayTotalCustomers();
                        break;

                    case 8:
                        System.out.println("Customer Directory Closed!");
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