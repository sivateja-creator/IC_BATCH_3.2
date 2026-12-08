import java.util.*;

public class D2T19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                for (int k = 1; k <= 3; k++) {
                    System.out.print(k + " ");
                }
            }
            System.out.println();
        }
    }
}