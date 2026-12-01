import java.util.Scanner;

public class NthPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int count = 0;
        int num = 1;

        while (count < n) {
            num++;
            boolean prime = true;

            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                count++;
            }
        }

        if (n > 0) {
            System.out.println("Nth Prime Number = " + num);
        } else {
            System.out.println("Enter a positive value");
        }

        sc.close();
    }
}