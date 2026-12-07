import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter number of years: ");
        double t = sc.nextDouble();

        double si = (p * r * t) / 100;

        double balance = p + si;

        System.out.println("Simple Interest: " + si);
        System.out.println("Final Bank Balance: " + balance);
    }
}