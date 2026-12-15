import java.util.Scanner;

public class AllPSB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 1, 2, 3 };
        int n = a.length;
        int sub[] = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print("[");
                for (int k = i; k <= j; k++) {
                    System.out.print(a[k]);
                    if (k < j)
                        System.out.print(",");

                }
                System.out.println("]");
            }
        }
        System.out.println("Total:" + (n * (n + 1) / 2));
    }
}