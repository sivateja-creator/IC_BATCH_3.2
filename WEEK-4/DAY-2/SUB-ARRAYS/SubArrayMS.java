public class SubArrayMS {
    public static void main(String[] args) {

        int a[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        int cs = a[0];
        int max = a[0];

        int start = 0, end = 0, temp = 0;

        for (int i = 1; i < a.length; i++) {

            if (a[i] > cs + a[i]) {
                cs = Math.max(a[i], cs + a[i]);
                temp = i;
            } else {
                cs = Math.max(a[i], cs + a[i]);
            }

            if (cs > max) {
                max = cs;
                start = temp;
                end = i;
            }
        }

        System.out.println("Subarray Sum: " + max);

        System.out.print("Subarray: ");

        for (int i = start; i <= end; i++) {
            System.out.print(a[i] + " ");
        }
    }
}