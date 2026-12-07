import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Idly - Rs.30");
        System.out.println("2. Dosa - Rs.50");
        System.out.println("3. Poori - Rs.40");
        System.out.println("4. Meals - Rs.100");
        System.out.println("5. Biryani - Rs.150");

        System.out.print("Enter food choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double price;

        switch (choice) {
            case 1:
                price = 30;
                break;

            case 2:
                price = 50;
                break;

            case 3:
                price = 40;
                break;

            case 4:
                price = 100;
                break;

            case 5:
                price = 150;
                break;

            default:
                System.out.println("Invalid Choice");
                sc.close();
                return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid Quantity");
        } else {
            System.out.println("Total Bill = Rs. " + (price * quantity));
        }

        sc.close();
    }
}