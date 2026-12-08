import java.util.*;

public class D2T4Q14Optimized {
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

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(a[i]);
        }

        HashSet<Integer> result = new HashSet<>();

        for (int i = 0; i < m; i++) {
            if (set.contains(b[i])) {
                result.add(b[i]);
            }
        }

        System.out.println("Intersection:");
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}