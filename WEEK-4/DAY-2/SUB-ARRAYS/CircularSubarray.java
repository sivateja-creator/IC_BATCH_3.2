public class CircularSubarray {
    public static void main(String[] args) {

        int a[] = { 5, -3, 5 };

        int total = 0;

        int maxCS = a[0];
        int maxSum = a[0];

        int minCS = a[0];
        int minSum = a[0];

        for (int i = 0; i < a.length; i++) {

            total += a[i];

            if (i > 0) {
                maxCS = Math.max(a[i], maxCS + a[i]);
                maxSum = Math.max(maxSum, maxCS);

                minCS = Math.min(a[i], minCS + a[i]);
                minSum = Math.min(minSum, minCS);
            }
        }

        int circularSum = total - minSum;

        if (maxSum < 0) {
            System.out.println("Maximum Sum: " + maxSum);
        } else {
            System.out.println("Maximum Sum: " +
                    Math.max(maxSum, circularSum));
        }
    }
}