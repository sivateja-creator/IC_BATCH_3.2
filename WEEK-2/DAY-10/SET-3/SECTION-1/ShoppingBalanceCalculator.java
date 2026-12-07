import java.util.Scanner;

public class ShoppingBalanceCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter available money: ");
        double money = sc.nextDouble();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        double total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();
            total = total + price;
        }

        double balance = money - total;

        System.out.println("Total Purchase: " + total);
        System.out.println("Remaining Balance: " + balance);
    }
}