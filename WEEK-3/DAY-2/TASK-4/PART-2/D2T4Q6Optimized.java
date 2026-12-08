import java.util.*;

public class D2T4Q6Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> printed = new HashSet<>();

        System.out.println("Duplicate Elements:");

        for (int i = 0; i < n; i++) {
            if (!seen.add(a[i])) {
                if (printed.add(a[i])) {
                    System.out.println(a[i]);
                }
            }
        }
    }
}