import java.util.*;

public class D2T4Q1Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        int count = 0;

        if (n > 1) {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }
        }

        if (n > 1 && count == 0) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}