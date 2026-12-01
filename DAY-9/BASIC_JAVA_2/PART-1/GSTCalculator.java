import java.util.Scanner;

public class GSTCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        System.out.print("Enter GST percentage: ");
        double gst = sc.nextDouble();

        double gstAmount = price * gst / 100;
        double finalAmount = price + gstAmount;

        System.out.println("GST Amount = " + gstAmount);
        System.out.println("Final Amount = " + finalAmount);

        sc.close();
    }
}