import java.util.Scanner;

public class FoodOrderingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Pizza - Rs.200");
        System.out.println("2. Burger - Rs.100");
        System.out.println("3. Sandwich - Rs.80");
        System.out.println("4. Biryani - Rs.150");

        System.out.print("Select food item: ");
        int choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        int price = 0;

        switch (choice) {
            case 1:
                price = 200;
                break;

            case 2:
                price = 100;
                break;

            case 3:
                price = 80;
                break;

            case 4:
                price = 150;
                break;

            default:
                System.out.println("Invalid Food Choice");
                return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid Quantity");
        } else {
            int total = price * quantity;

            System.out.println("Food Price: Rs." + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Total Bill: Rs." + total);
        }
    }
}