import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        n = Math.abs(n);
        int count = 0;

        do {
            count++;
            n /= 10;
        } while (n != 0);

        System.out.println("Number of Digits: " + count);
    }
}