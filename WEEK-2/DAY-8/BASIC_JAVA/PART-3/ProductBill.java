import java.util.Scanner;

public class ProductBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");
        System.out.println("4. Other");

        System.out.print("Enter category: ");
        int choice = sc.nextInt();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        double discount;

        switch (choice) {
            case 1:
                discount = price * 0.10;
                break;

            case 2:
                discount = price * 0.20;
                break;

            case 3:
                discount = price * 0.05;
                break;

            case 4:
                discount = 0;
                break;

            default:
                System.out.println("Invalid Category");
                return;
        }

        double finalBill = price - discount;

        System.out.println("Original Price: " + price);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);
    }
}