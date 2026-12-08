import java.util.*;

public class D2T4Q30Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;

        if (temp <= 0) {
            System.out.println("Not Power of Two");
            return;
        }

        while (temp % 2 == 0) {
            temp = temp / 2;
        }

        if (temp == 1) {
            System.out.println("Power of Two");
        } else {
            System.out.println("Not Power of Two");
        }
    }
}