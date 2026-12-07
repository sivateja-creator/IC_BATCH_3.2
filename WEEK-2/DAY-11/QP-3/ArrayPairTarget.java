import java.util.Scanner;

public class ArrayPairTarget {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target value: ");
        int target = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if ((long) arr[i] + arr[j] == target) {

                    System.out.println("(" + arr[i] + ", " + arr[j] + ")");

                    found = true;
                }
            }
        }

        if (found == false) {
            System.out.println("No pairs found");
        }

        sc.close();
    }
}