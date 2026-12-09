import java.util.*;

public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array size:");
        int[] a = new int[sc.nextInt()];
        System.out.print("Enter Array Elements:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Array:" + Arrays.toString(a));
        System.out.println("TC:O(n) SC:O(1)");
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }
        System.out.println("sum:" + sum);
        System.out.println("TC:O(n) SC:O(1)");
        double average = 0;
        average = (double) sum / a.length;
        System.out.println("Average:" + average);
        System.out.println("TC:O(n)  SC:O(1)");
        int evencount = 0;
        int oddcount = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                evencount++;
            } else {
                oddcount++;
            }
        }
        System.out.println("Even count:" + evencount);
        System.out.println("Odd count:" + oddcount);
        System.out.println("TC:O(n) SC:O(1)");
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println("Largest:" + max);
        System.out.println("TC:O(n) SC:O(1)");

        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        System.out.println("Smallest:" + min);
        System.out.println("TC:O(n) SC:O(1)");
        System.out.println("Enter key");
        int key = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) {
                System.out.println("Element found at:" + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Not found");
        }
        System.out.println("TC:O(n) SC:O(1)");
        int positive = 0, negative = 0, zero = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0)
                positive++;
            else if (a[i] < 0)
                negative++;
            else
                zero++;
        }
        System.out.println("positive count:" + positive);
        System.out.println("Negative count:" + negative);
        System.out.println("Zero count:" + zero);
        System.out.println("TC:O(n) SC:O(1)");
        for (int i = a.length - 1; i >= 0; i--) {
            a[i] = sc.nextInt();
        }
        System.out.println("Reversed Array:" + Arrays.toString(a));
        System.out.println("TC:O(n) SC:O(1)");
        int[] copy = Arrays.copyOf(a, 5);
        System.out.println("Copied Array:" + Arrays.toString(copy));
        System.out.println("TC:O(n) SC:O(1)");
    }
}
