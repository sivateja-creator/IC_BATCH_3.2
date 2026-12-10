import java.util.Arrays;
public class Range_sum_query_prefix {
    public static void main(String[] args) {
        int a[] = { 2, 4, 6, 8, 10 };
        int n=a.length;
        int ps[] = new int[n];
        ps[0] = a[0];
        for (int i = 1; i < n; i++) {
            ps[i] = ps[i - 1] + a[i];
        }
        int r=3,l=1;
        int sum;
        if(l==0) sum=ps[r];
        else sum=ps[r]-ps[l-1];
        System.out.println(sum);
    }
}