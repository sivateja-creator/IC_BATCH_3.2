public class KadnesAlg {
    public static void main(String[] args) {

        int a[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        int cs = a[0];
        int max = a[0];

        for (int i = 1; i < a.length; i++) {

            cs = Math.max(a[i], cs + a[i]);

            max = Math.max(max, cs);
        }

        System.out.println("Maximum Subarray Sum: " + max);
    }
}