import java.util.*;

public class D2T4Q2Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        int temp = n;
        boolean palindrome = true;

        if (n < 0) {
            palindrome = false;
        } else {
            int divisor = 1;

            while (temp / divisor >= 10) {
                divisor = divisor * 10;
            }

            while (temp > 0) {
                int first = temp / divisor;
                int last = temp % 10;

                if (first != last) {
                    palindrome = false;
                    break;
                }

                temp = (temp % divisor) / 10;
                divisor = divisor / 100;
            }
        }

        if (palindrome) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }
    }
}