import java.util.*;

public class Task3BankTransactionFinder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter transaction amounts:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target amount: ");
        int target = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            int complement = target - arr[i];

            if (map.containsKey(complement)) {

                System.out.println("Matching Transactions Found!");

                System.out.println("First Value: " + complement);
                System.out.println("Second Value: " + arr[i]);

                System.out.println("First Index: " + map.get(complement));
                System.out.println("Second Index: " + i);

                found = true;
                break;
            }

            map.putIfAbsent(arr[i], i);
        }

        if (!found) {
            System.out.println("No matching transactions");
        }

        sc.close();
    }
}