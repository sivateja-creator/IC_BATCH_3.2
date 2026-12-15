import java.util.*;
public class Subarray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3 };
        int n = arr.length;
        int sub[] = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print("[");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);
                    if (k < j)
                        System.out.print(",");
                }
                System.out.println("]");
            }
        }
        System.out.print("Total:" + (n * (n + 1) / 2));
    }
}
