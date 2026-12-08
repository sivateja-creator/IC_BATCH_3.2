import java.util.*;

public class D2T4Q15Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter First Sorted Array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter Second Array Size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter Second Sorted Array:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] c = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }

        while (i < n) {
            c[k] = a[i];
            i++;
            k++;
        }

        while (j < m) {
            c[k] = b[j];
            j++;
            k++;
        }

        System.out.println("Merged Sorted Array:");

        for (int x = 0; x < c.length; x++) {
            System.out.print(c[x] + " ");
        }
    }
}