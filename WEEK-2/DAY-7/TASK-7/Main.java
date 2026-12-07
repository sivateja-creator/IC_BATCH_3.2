import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();

        try {
            while (true) {
                System.out.println("\n--- Online Shopping Order Management ---");
                System.out.println("1. Insert Customer");
                System.out.println("2. Insert Product");
                System.out.println("3. Create Order");
                System.out.println("4. Display All Orders");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customerName = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        Customer customer = new Customer(customerId, customerName, email);
                        dao.insertCustomer(customer);
                        break;

                    case 2:
                        System.out.print("Enter Product ID: ");
                        int productId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String productName = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        if (price <= 0) {
                            System.out.println("Enter a valid price!");
                            break;
                        }

                        Product product = new Product(productId, productName, price);
                        dao.insertProduct(product);
                        break;

                    case 3:
                        System.out.print("Enter Order ID: ");
                        int orderId = sc.nextInt();

                        System.out.print("Enter Customer ID: ");
                        customerId = sc.nextInt();

                        System.out.print("Enter Product ID: ");
                        productId = sc.nextInt();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        if (quantity <= 0) {
                            System.out.println("Enter a valid quantity!");
                            break;
                        }

                        System.out.print("Enter Customer Name: ");
                        sc.nextLine();
                        customerName = sc.nextLine();

                        System.out.print("Enter Customer Email: ");
                        email = sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        productName = sc.nextLine();

                        System.out.print("Enter Product Price: ");
                        price = sc.nextDouble();

                        if (price <= 0) {
                            System.out.println("Enter a valid price!");
                            break;
                        }

                        Customer c = new Customer(customerId, customerName, email);
                        Product p = new Product(productId, productName, price);
                        Order order = new Order(orderId, c, p, quantity);

                        dao.createOrder(order);
                        break;

                    case 4:
                        dao.displayOrders();
                        break;

                    case 5:
                        System.out.println("Shopping Management System Closed!");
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