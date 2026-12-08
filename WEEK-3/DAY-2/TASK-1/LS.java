import java.util.*;

public class LS {
    public static void main(String[] args) {
        Scanner mg = new Scanner(System.in);
        System.out.println("Enter size of the array:");
        int n = mg.nextInt();
        if (n == 0) {
            System.out.println("Invalid Array!");
            return;
        }
        int[] a = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = mg.nextInt();
        }
        System.out.println("Enter key:");
        int key = mg.nextInt();
        int position = -1;
        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                position = i;
                break;
            }
        }
        if (position != -1) {
            System.out.println("Element found at index:" + position);
        } else {
            System.out.println("Element Not Found!");
        }
    }
}