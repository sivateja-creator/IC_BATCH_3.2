import java.util.*;

public class D2T4Q7Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        int largest = a[n - 1];
        int second = Integer.MIN_VALUE;
        boolean found = false;

        for (int i = n - 2; i >= 0; i--) {
            if (a[i] != largest) {
                second = a[i];
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Second Largest: " + second);
        } else {
            System.out.println("Second Largest Does Not Exist");
        }
    }
}