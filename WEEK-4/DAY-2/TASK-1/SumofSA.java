import java.util.Scanner;

public class SumofSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 1, 2, 3 };
        int n = a.length;
        int sub[] = new int[n];
       
        for (int i = 0; i < n; i++) {
             int sum = 0;
            for (int j = i; j < n; j++) {
                sum += a[j];
                System.out.println("sum : " + sum);
            }

        }

    }
}