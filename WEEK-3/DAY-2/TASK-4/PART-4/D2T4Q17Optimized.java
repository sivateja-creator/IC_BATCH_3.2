import java.util.*;

public class D2T4Q17Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            if (set.contains(a[i] + k) || set.contains(a[i] - k)) {
                System.out.println("Pair Found with: " + a[i]);
                return;
            }

            set.add(a[i]);
        }

        System.out.println("Pair Not Found");
    }
}