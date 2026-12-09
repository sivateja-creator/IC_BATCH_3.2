import java.util.*;

public class PrintAll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array size:");
        int[] a = new int[sc.nextInt()];
        int sum = 0;
        System.out.print("Enter Array Elements:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
            sum = sum + a[i];
            System.out.print(a[i]+" ");
        }
        
        System.out.println("sum:" + sum);
    }
}
