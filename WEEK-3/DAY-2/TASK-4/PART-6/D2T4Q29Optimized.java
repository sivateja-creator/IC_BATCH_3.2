import java.util.*;

public class D2T4Q29Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        long n = sc.nextLong();

        long sum = n * (n + 1) / 2;

        System.out.println("Sum: " + sum);
    }
}