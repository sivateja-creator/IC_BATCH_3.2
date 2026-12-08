import java.util.*;

public class D2T16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter First Array Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter Second Array Size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter Second Array Elements:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        System.out.println("All Possible Pairs:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println(a[i] + " " + b[j]);
            }
        }
    }
}