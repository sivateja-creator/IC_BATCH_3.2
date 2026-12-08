import java.util.*;

public class reverse {
    public static void main(String args[]) {
        Scanner og = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n = og.nextInt();
        int rev = 0;
        for (int i = n; i > 0; i = i / 10) {
            if (n > 0) {
                int digit = i % 10;
                rev = rev * 10 + digit;
            } else {
                System.out.println("Invalid!");
            }
        }
        System.out.print("Reverse:" + rev);
    }
}
