import java.util.*;

public class D2T4Q5Brute {

    static int power(int digit, int count) {
        int result = 1;

        for (int i = 1; i <= count; i++) {
            result = result * digit;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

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

        temp = n;

        for (int i = count - 1; i >= 0; i--) {
            a[i] = temp % 10;
            temp = temp / 10;
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum = sum + power(a[i], count);
        }

        if (n >= 0 && sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}