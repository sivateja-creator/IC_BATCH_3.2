import java.util.*;

public class D2T4Q3Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        String n = sc.next();

        int sum = 0;

        for (int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';
            sum = sum + digit;
        }

        System.out.println("Sum of Digits: " + sum);
    }
}