public class SumSA {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3 };
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                System.out.print("[");
                sum += arr[j];
                System.out.println("sub array ending at " + j + " = sum:" + sum);
            }
        }

    }

}