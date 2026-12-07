import java.util.Scanner;

public class DigitDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int largest = 0;
        int smallest = 9;

        do {
            int digit = n % 10;

            if (digit > largest) {
                largest = digit;
            }

            if (digit < smallest) {
                smallest = digit;
            }

            n /= 10;

        } while (n > 0);

        System.out.println("Difference = " + (largest - smallest));

        sc.close();
    }
}