import java.util.Scanner;

public class CurrencyNotes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        int n;

        n = amount / 500;
        System.out.println("500 Notes: " + n);
        amount = amount % 500;

        n = amount / 200;
        System.out.println("200 Notes: " + n);
        amount = amount % 200;

        n = amount / 100;
        System.out.println("100 Notes: " + n);
        amount = amount % 100;

        n = amount / 50;
        System.out.println("50 Notes: " + n);
        amount = amount % 50;

        n = amount / 20;
        System.out.println("20 Notes: " + n);
        amount = amount % 20;

        n = amount / 10;
        System.out.println("10 Notes: " + n);
        amount = amount % 10;

        n = amount / 5;
        System.out.println("5 Notes: " + n);
        amount = amount % 5;

        n = amount / 2;
        System.out.println("2 Notes: " + n);
        amount = amount % 2;

        n = amount / 1;
        System.out.println("1 Notes: " + n);
    }
}