import java.util.Scanner;

public class ParcelShippingCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parcel weight in kg: ");
        double weight = sc.nextDouble();

        if (weight <= 0) {
            System.out.println("Invalid Weight");
        } else if (weight <= 1) {
            System.out.println("Shipping Charge: Rs.50");
        } else if (weight <= 5) {
            System.out.println("Shipping Charge: Rs.100");
        } else if (weight <= 10) {
            System.out.println("Shipping Charge: Rs.200");
        } else {
            System.out.println("Shipping Charge: Rs.300");
        }
    }
}