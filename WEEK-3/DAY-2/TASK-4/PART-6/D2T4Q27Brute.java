import java.util.*;

public class D2T4Q27Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = Math.abs(sc.nextInt());

        System.out.print("Enter second number: ");
        int b = Math.abs(sc.nextInt());

        if (a == 0 || b == 0) {
            System.out.println("LCM: 0");
            return;
        }

        int max = Math.max(a, b);
        int lcm = max;

        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                break;
            }

            lcm += max;
        }

        System.out.println("LCM: " + lcm);
    }
}