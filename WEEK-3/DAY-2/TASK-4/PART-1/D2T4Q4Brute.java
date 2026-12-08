import java.util.*;

public class D2T4Q4Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        n = Math.abs(n);

        int temp = n;
        int count = 0;

        if (temp == 0) {
            count = 1;
        }

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int[] a = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            a[i] = n % 10;
            n = n / 10;
        }

        int max = a[0];

        for (int i = 1; i < count; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }

        System.out.println("Largest Digit: " + max);
    }
}