import java.util.*;

public class D2T4Q15Brute {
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

        for (int i = 0; i < n; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < m; i++) {
            c[n + i] = b[i];
        }

        Arrays.sort(c);

        System.out.println("Merged Sorted Array:");

        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}