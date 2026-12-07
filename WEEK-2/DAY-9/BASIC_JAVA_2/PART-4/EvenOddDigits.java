import java.util.Scanner;

public class EvenOddDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int even = 0;
        int odd = 0;

        if (n == 0) {
            even = 1;
        }

        while (n > 0) {
            int digit = n % 10;

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            n = n / 10;
        }

        System.out.println("Even Digits = " + even);
        System.out.println("Odd Digits = " + odd);

        sc.close();
    }
}