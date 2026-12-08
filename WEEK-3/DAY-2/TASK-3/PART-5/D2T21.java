import java.util.*;

public class D2T21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int power = 1;

        while (power <= n) {
            System.out.println(power);
            power = power * 2;
        }
    }
}