import java.util.*;

public class D2T4Q11Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] != 0) {
                a[k] = a[i];
                k++;
            }
        }

        while (k < n) {
            a[k] = 0;
            k++;
        }

        System.out.println("After Moving Zeros:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}