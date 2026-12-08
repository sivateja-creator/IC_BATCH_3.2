import java.util.*;

public class D2T4Q10Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter Number of Queries: ");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            System.out.print("Enter Query: ");
            int key = sc.nextInt();

            int count = 0;

            for (int j = 0; j < n; j++) {
                if (a[j] == key) {
                    count++;
                }
            }

            System.out.println("Frequency: " + count);
        }
    }
}