import java.util.*;

public class D2T4Q11Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] != 0) {
                b[k] = a[i];
                k++;
            }
        }

        System.out.println("After Moving Zeros:");

        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }
    }
}