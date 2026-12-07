import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int sum = 0;

        if (n < 0) {
            System.out.println("Not a Strong Number");
            return;
        }

        do {
            int digit = n % 10;
            int fact = 1;

            for (int i = 1; i <= digit; i++) {
                fact *= i;
            }

            sum += fact;
            n /= 10;

        } while (n > 0);

        if (sum == original)
            System.out.println("Strong Number");
        else
            System.out.println("Not a Strong Number");
    }
}