import java.util.Scanner;

public class ArrayRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K value: ");
        int k = sc.nextInt();

        if (n > 0) {
            k = k % n;

            for (int r = 1; r <= k; r++) {

                int first = arr[0];

                for (int i = 0; i < n - 1; i++) {
                    arr[i] = arr[i + 1];
                }

                arr[n - 1] = first;
            }
        }

        System.out.println("Rotated Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}