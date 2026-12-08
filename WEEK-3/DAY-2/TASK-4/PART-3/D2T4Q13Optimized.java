import java.util.*;

public class D2T4Q13Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Sorted Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        if (n > 0) {
            int k = 1;

            for (int i = 1; i < n; i++) {
                if (a[i] != a[k - 1]) {
                    a[k] = a[i];
                    k++;
                }
            }

            System.out.println("Array After Removing Duplicates:");

            for (int i = 0; i < k; i++) {
                System.out.print(a[i] + " ");
            }
        }
    }
}