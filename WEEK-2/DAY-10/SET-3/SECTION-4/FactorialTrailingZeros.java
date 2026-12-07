import java.util.Scanner;

public class FactorialTrailingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;

        while (n >= 5) {
            n = n / 5;
            count += n;
        }

        System.out.println("Trailing Zeros = " + count);
    }
}