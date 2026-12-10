public class Range_sum_query {
    public static void main(String[] args) {
        int a[]={2,4,6,8,10};
        int l=1;
        int r=3;
        int sum=0;
        for(int i=l;i<=r;i++){
            sum+=a[i];
        }
            System.out.print("sum:"+sum);
    }
}
