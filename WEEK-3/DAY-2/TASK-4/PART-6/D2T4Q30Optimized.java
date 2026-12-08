import java.util.*;

public class D2T4Q30Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0 && (n & (n - 1)) == 0) {
            System.out.println("Power of Two");
        } else {
            System.out.println("Not Power of Two");
        }
    }
}