import java.util.*;

public class Even {
    public static void main(String args[]) {
        Scanner og = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n = og.nextInt();
        System.out.println("Even numbers:");
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print(+i + " ");
            }
        }
    }
}
