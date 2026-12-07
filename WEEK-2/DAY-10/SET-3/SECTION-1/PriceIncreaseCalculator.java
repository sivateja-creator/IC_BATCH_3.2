import java.util.Scanner;

public class PriceIncreaseCalculator  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter old price: ");
        double oldPrice = sc.nextDouble();

        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();

        double increase = newPrice - oldPrice;

        double percentage = (increase / oldPrice) * 100;

        System.out.println("Price Increase: " + increase);
        System.out.println("Increase Percentage: " + percentage + "%");
    }
}