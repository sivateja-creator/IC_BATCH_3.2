
import java.util.Scanner;

public class  SAwithsmall_length{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 2, 3, 1, 2, 4, 3};
        int target=7;
        int n = a.length;
        int min= Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int sum=0;
            for (int j = i; j < n; j++) {
               sum+=a[j];
              if(sum>target){
                min=Math.min(target, j-i+1);

              }

            }

        }
        System.out.println("Smallest length:" + min);

    }
}