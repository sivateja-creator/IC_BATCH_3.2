import java.util.Scanner;

public class NumberSystemCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Decimal Number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a Positive Number!");
            sc.close();
            return;
        }

        int temp = n;

        String binary = "";
        String octal = "";
        String hexadecimal = "";

        if (temp == 0) {
            binary = "0";
            octal = "0";
            hexadecimal = "0";
        }

        while (temp > 0) {

            binary = (temp % 2) + binary;
            temp = temp / 2;
        }

        temp = n;

        while (temp > 0) {

            octal = (temp % 8) + octal;
            temp = temp / 8;
        }

        temp = n;

        char[] hex = {
                '0', '1', '2', '3', '4', '5',
                '6', '7', '8', '9', 'A', 'B',
                'C', 'D', 'E', 'F'
        };

        while (temp > 0) {

            int remainder = temp % 16;

            hexadecimal = hex[remainder] + hexadecimal;

            temp = temp / 16;
        }

        System.out.println("Binary: " + binary);
        System.out.println("Octal: " + octal);
        System.out.println("Hexadecimal: " + hexadecimal);

        sc.close();
    }
}