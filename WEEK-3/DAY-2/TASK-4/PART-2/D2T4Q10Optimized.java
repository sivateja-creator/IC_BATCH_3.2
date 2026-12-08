import java.util.*;

public class D2T4Q10Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        System.out.print("Enter Number of Queries: ");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            System.out.print("Enter Query: ");
            int key = sc.nextInt();

            System.out.println("Frequency: " + map.getOrDefault(key, 0));
        }
    }
}