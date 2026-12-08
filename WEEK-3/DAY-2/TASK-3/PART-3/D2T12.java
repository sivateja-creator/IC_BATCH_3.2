import java.util.*;

public class D2T12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter Array Elements:");
        int sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }
        double average = sum / n;
        System.out.println("sum:" + sum);
        System.out.println("Average:" + average);

    }
}