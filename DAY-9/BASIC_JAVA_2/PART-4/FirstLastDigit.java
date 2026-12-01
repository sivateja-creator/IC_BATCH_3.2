import java.util.Scanner;

public class FirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int last = n % 10;
        int first = n;

        while (first >= 10) {
            first = first / 10;
        }

        System.out.println("First Digit = " + first);
        System.out.println("Last Digit = " + last);

        sc.close();
    }
}