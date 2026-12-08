import java.util.*;

public class D2T4Q20Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean found = false;

        for (int i = 0; i < n; i++) {
            int leftSum = 0;
            int rightSum = 0;

            for (int j = 0; j < i; j++) {
                leftSum += a[j];
            }

            for (int j = i + 1; j < n; j++) {
                rightSum += a[j];
            }

            if (leftSum == rightSum) {
                System.out.println("Equilibrium Index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Equilibrium Index");
        }
    }
}