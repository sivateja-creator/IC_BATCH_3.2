import java.util.*;

public class SNno {
    public static void main(String[] args) {
        Scanner mg = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n = mg.nextInt();
        int sum=0;
        for (int i = 0; i <= n; i++) {
            sum=sum+i;
        }
        System.out.println("Sum:"+sum);
    }
}
