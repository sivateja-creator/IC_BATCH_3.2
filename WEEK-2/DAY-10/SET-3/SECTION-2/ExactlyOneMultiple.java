import java.util.Scanner;

public class ExactlyOneMultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if ((n % 4 == 0 && n % 6 != 0) || (n % 4 != 0 && n % 6 == 0)) {
            System.out.println("Multiple of Exactly One of 4 and 6");
        } else {
            System.out.println("Not a Multiple of Exactly One of 4 and 6");
        }
    }
}