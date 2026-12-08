import java.util.*;

public class D2T4Q19Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("Array Is Empty");
            return;
        }

        int currentSum = a[0];
        int maxSum = a[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.max(a[i], currentSum + a[i]);

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Maximum Subarray Sum: " + maxSum);
    }
}