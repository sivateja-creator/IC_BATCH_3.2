import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int digits = String.valueOf(Math.abs((long) n)).length();

        if (digits == 1) {
            System.out.println("One Digit Number");
        } else if (digits == 2) {
            System.out.println("Two Digit Number");
        } else if (digits == 3) {
            System.out.println("Three Digit Number");
        } else {
            System.out.println("More Than Three Digit Number");
        }

        sc.close();
    }
}