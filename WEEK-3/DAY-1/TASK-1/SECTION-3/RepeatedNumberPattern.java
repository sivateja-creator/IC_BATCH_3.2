import java.util.Scanner;

public class RepeatedNumberPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        String num = String.valueOf(n);

        for (int i = 0; i < num.length(); i++) {

            int digit = num.charAt(i) - '0';

            for (int j = 1; j <= i + 1; j++) {

                System.out.print(digit);
            }

            System.out.println();
        }

        sc.close();
    }
}