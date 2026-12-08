import java.util.*;

public class D2T26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
        }

        System.out.println("Array Elements:");

        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
    }
}