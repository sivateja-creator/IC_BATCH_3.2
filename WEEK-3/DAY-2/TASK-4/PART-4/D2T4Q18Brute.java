import java.util.*;

public class D2T4Q18Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        if (n < 2) {
            System.out.println("At Least Two Elements Required");
            return;
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int sum = a[i] + a[j];

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}