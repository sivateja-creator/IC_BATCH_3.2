import java.util.*;

public class D2T27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter Array Elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            b[i] = a[i];
        }

        System.out.println("Copied Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }
    }
}