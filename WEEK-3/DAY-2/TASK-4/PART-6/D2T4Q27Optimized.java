import java.util.*;

public class D2T4Q27Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        long a = Math.abs(sc.nextLong());

        System.out.print("Enter second number: ");
        long b = Math.abs(sc.nextLong());

        long x = a;
        long y = b;

        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }

        long gcd = x;
        long lcm = (a == 0 || b == 0) ? 0 : (a / gcd) * b;

        System.out.println("LCM: " + lcm);
    }
}