import java.util.*;

public class D2T28 {

    static int sum(int[] a, int index) {
        if (index == a.length) {
            return 0;
        }

        return a[index] + sum(a, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter Array Elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int result = sum(a, 0);

        System.out.println("Sum: " + result);
    }
}