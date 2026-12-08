import java.util.*;

public class D2T25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int power = 1;

        while (power <= n / 2) {
            power = power * 2;
        }

        if (n >= 1) {
            System.out.println("Largest Power of 2: " + power);
        } else {
            System.out.println("No Positive Power of 2");
        }
    }
}