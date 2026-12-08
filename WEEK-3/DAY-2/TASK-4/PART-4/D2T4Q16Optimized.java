import java.util.*;

public class D2T4Q16Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter Target: ");
        int target = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int required = target - a[i];

            if (set.contains(required)) {
                System.out.println(required + " + " + a[i] + " = " + target);
                found = true;
                break;
            }

            set.add(a[i]);
        }

        if (!found) {
            System.out.println("Pair Not Found");
        }
    }
}