import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long square = (long) n * n;
        int digits = String.valueOf(n).length();

        long divisor = 1;

        for (int i = 1; i <= digits; i++) {
            divisor *= 10;
        }

        if (n >= 0 && square % divisor == n) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not an Automorphic Number");
        }

        sc.close();
    }
}