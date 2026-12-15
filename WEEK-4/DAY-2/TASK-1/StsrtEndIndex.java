import java.util.Scanner;

public class StsrtEndIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 1, 2, 3 };
        int n = a.length;
        int sub[] = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print("Start : " + i + " , End : " + j + "-->");
                for (int k = i; k <= j; k++) {
                    System.out.print(a[k]);
                }
                System.out.println();
            }

        }
    }
}