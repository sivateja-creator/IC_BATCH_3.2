import java.util.Scanner;

public class Minsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 2, -1, 3, -4, 5 };
        int n = a.length;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int sum=0;
            for (int j = i; j < n; j++) {
               sum+=a[j];
               min=Math.min(min,sum);

            }

        }
        System.out.println("Min sum:" + min);

    }
}