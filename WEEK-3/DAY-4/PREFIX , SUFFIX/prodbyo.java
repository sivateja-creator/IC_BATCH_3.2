public class prodbyo {
    public static void main(String[] args) {
        int a[] = { 2, 4, 6, 8 };
        int n = a.length;
        int prefix[] = new int[n];
        int sufix[] = new int[n];
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * a[i - 1];
        }
        sufix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            sufix[i] = sufix[i + 1] * a[i + 1];
        }
        int result[] = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * sufix[i];
        }
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
