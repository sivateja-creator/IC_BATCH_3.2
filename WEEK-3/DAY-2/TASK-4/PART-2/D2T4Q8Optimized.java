import java.util.*;

public class D2T4Q8Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int[] a = new int[n - 1];

        System.out.println("Enter Array Elements:");
        int sum = 0;

        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
            sum = sum + a[i];
        }

        int total = n * (n + 1) / 2;

        System.out.println("Missing Number: " + (total - sum));
    }
}