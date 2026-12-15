import java.util.Scanner;

public class EvenSAsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 1, 2, 3 };
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += a[j];
                if (sum % 2 == 0){
                    System.out.print("Sub Array:");
                for (int k = i; k <=j; k++) {
                    System.out.print(a[k] + " ");
                }
                System.out.println("Sum:" + sum);
            }
            }

        }

    }
}