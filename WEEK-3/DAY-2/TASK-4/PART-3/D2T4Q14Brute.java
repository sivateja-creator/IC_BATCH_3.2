import java.util.*;

public class D2T4Q14Brute {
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

        System.out.println("Intersection:");

        for (int i = 0; i < n; i++) {
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (a[i] == a[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = 0; j < m; j++) {
                    if (a[i] == b[j]) {
                        System.out.print(a[i] + " ");
                        break;
                    }
                }
            }
        }
    }
}