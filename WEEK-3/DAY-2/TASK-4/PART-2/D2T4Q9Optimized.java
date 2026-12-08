import java.util.*;

public class D2T4Q9Optimized {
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
        int result = -1;

        for (int i = n - 1; i >= 0; i--) {
            if (seen.contains(a[i])) {
                result = a[i];
            }

            seen.add(a[i]);
        }

        if (result != -1) {
            System.out.println("First Repeating Element: " + result);
        } else {
            System.out.println("No Repeating Element");
        }
    }
}