import java.util.*;

public class D2T4Q20Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Elements:");

        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            totalSum += a[i];
        }

        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - a[i];

            if (leftSum == rightSum) {
                System.out.println("Equilibrium Index: " + i);
                found = true;
                break;
            }

            leftSum += a[i];
        }

        if (!found) {
            System.out.println("No Equilibrium Index");
        }
    }
}