import java.util.Scanner;

public class NumberToWords {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] ones = {
                "Zero", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"
        };

        String[] teens = {
                "Ten", "Eleven", "Twelve", "Thirteen",
                "Fourteen", "Fifteen", "Sixteen",
                "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
                "", "", "Twenty", "Thirty", "Forty",
                "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("Invalid Number!");
        } else {

            int hundred = n / 100;
            int remainder = n % 100;

            System.out.print(ones[hundred] + " Hundred ");

            if (remainder >= 10 && remainder <= 19) {
                System.out.println(teens[remainder - 10]);
            } else {

                int ten = remainder / 10;
                int one = remainder % 10;

                if (ten > 0) {
                    System.out.print(tens[ten] + " ");
                }

                if (one > 0) {
                    System.out.print(ones[one]);
                }
            }
        }

        sc.close();
    }
}