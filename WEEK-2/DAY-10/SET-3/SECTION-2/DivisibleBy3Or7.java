import java.util.Scanner;

public class DivisibleBy3Or7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n % 3 == 0 && n % 7 == 0) {
            System.out.println("Divisible by both 3 and 7");
        } else if (n % 3 == 0) {
            System.out.println("Divisible by 3");
        } else if (n % 7 == 0) {
            System.out.println("Divisible by 7");
        } else {
            System.out.println("Not divisible by 3 or 7");
        }
    }
}