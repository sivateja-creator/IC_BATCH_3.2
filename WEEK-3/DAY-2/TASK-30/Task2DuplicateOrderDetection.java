import java.util.*;

public class Task2DuplicateOrderDetection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of orders: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter order IDs:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> seen = new HashSet<>();

        HashSet<Integer> duplicates = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {

            if (!seen.add(arr[i])) {
                duplicates.add(arr[i]);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No Duplicate Order IDs Found!");
        } else {
            System.out.println("Duplicate Order IDs:");

            for (int id : duplicates) {
                System.out.println(id);
            }
        }

        sc.close();
    }
}