import java.util.*;

public class Shoppingcart{

    public static void main(String[] args) {

        Scanner mg = new Scanner(System.in);

        double sub_total = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter price of product " + i + ":");
            double price = mg.nextDouble();

            System.out.println("Enter quantity of product " + i + ":");
            int quantity = mg.nextInt();

            sub_total = sub_total + (price * quantity);
        }

        double gst = sub_total * 0.18;

        double discount = 0;

        if (sub_total > 3000) {
            discount = sub_total * 0.05;
        }

        double final_bill = sub_total + gst - discount;

        System.out.println("Subtotal: " + sub_total);
        System.out.println("GST (18%): " + gst);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + final_bill);

        mg.close();
    }
}