//product of array except itself 
public class Product {
    public static void main(String[] args) {
        int a[] = { 1, 2, 3, 4 };
        int l = a.length;
        int[] result = new int[l];
        for (int i = 0; i < l; i++) {
            int product = 1;
            for (int j = 0; j < l; j++) {
                if (i != j) {
                    product *= a[j];
                }
            }
            result[i] = product;
        }
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
