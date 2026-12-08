import java.util.*;

public class PDN {
    public static void main(String args[]) {
        Scanner og = new Scanner(System.in);
        System.out.print("Enter a Number:");
        long n = og.nextLong();
        int product = 1;
        for (long i = n; i > 0; i = i / 10) {
            product *= i % 10;
        }
        System.out.println("product:" + product);
    }
}
