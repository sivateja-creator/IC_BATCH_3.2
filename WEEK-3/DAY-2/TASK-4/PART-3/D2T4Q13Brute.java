import java.util.*;

public class D2T4Q13Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter Sorted Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = 0;

        for (int i = 0; i < n; i++) {
            boolean duplicate = false;

            for (int j = 0; j < k; j++) {
                if (a[i] == b[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                b[k] = a[i];
                k++;
            }
        }

        System.out.println("Array After Removing Duplicates:");

        for (int i = 0; i < k; i++) {
            System.out.print(b[i] + " ");
        }
    }
}