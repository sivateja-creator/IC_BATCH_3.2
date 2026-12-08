import java.util.*;

public class D2T22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        int count = 0;

        while (n != 0) {
            n = n / 5;
            count++;
        }

        System.out.println("Number of Divisions: " + count);
    }
}