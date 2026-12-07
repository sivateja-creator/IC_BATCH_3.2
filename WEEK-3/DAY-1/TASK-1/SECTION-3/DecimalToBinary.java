import java.util.Scanner;

public class DecimalToBinary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Decimal Number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a Positive Number!");
        } else if (n == 0) {
            System.out.println("Binary: 0");
        } else {

            int binary = 0;
            int place = 1;

            while (n > 0) {

                int remainder = n % 2;

                binary = binary + remainder * place;

                place = place * 10;

                n = n / 2;
            }

            System.out.println("Binary: " + binary);
        }

        sc.close();
    }
}