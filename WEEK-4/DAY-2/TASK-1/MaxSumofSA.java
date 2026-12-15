import java.util.Scanner;

public class MaxSumofSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 2, -1, 3, -4, 5 };
        int n = a.length;
        int sub[] = new int[n];
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += a[k];
                }
                if (sum > max)
                    max = sum;

            }

        }
        System.out.println("Max sum:" + max);

    }
}