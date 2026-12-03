
//Write a program to print all numbers between 1 and N that are divisible by both 2 and 5
import java.util.*;

public class Divisible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value:");
        int n = sc.nextInt();
        System.out.println("Divisible by 2 and 5:");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0 && i % 5 == 0) {
                System.out.println(i);
            }
        }
    }
}
