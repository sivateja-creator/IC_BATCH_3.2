import java.util.Scanner;
public class DiscountBill{
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the product price: ");
double price=sc.nextDouble();
System.out.println("Enter the discount percentage:");
double discount=sc.nextDouble();
double discountedprice=price-(price*discount/100);
System.out.println("The discounted price is: "+discountedprice);
    }
}