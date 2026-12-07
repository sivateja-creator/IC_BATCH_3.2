import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        int sum = 0;

        do {
            System.out.print("Enter a number (0 to stop): ");
            n = sc.nextInt();

            sum = sum + n;

        } while (n != 0);

        System.out.println("Total Sum = " + sum);

        sc.close();
    }
}