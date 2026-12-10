import java.util.Arrays;
import java.util.Scanner;
public class Suffix_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[sc.nextInt()];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int suffix[] = new int[a.length];
        suffix[a.length - 1] = a[a.length - 1];
        for (int i = a.length - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + a[i];
        }
        System.out.println(Arrays.toString(suffix));
    }
}
