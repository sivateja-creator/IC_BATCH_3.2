import java.util.Scanner;

public class AmicableNumbers {

    public static int sumFactors(int n) {
        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > 0 && b > 0 &&
            sumFactors(a) == b && sumFactors(b) == a) {
            System.out.println("Amicable Numbers");
        } else {
            System.out.println("Not Amicable Numbers");
        }

        sc.close();
    }
}