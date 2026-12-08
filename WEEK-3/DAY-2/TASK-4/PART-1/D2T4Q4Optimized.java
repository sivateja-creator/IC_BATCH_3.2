import java.util.*;

public class D2T4Q4Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        n = Math.abs(n);

        int max = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit > max) {
                max = digit;
            }

            n = n / 10;
        }

        System.out.println("Largest Digit: " + max);
    }
}