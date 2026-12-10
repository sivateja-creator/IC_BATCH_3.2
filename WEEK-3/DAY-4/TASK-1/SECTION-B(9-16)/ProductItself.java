import java.util.*;
public class ProductItself {
    public static void main(String[] args) {
        int a[]={1,2,3,4};
        int n=a.length;
        int prefix[]=new int[n];
        int suffix[]=new int[n];
         prefix[0]=1;
         for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]*a[i-1];
         }
         suffix[n-1]=1;
         for(int i=n-2;i>=0;i--){
            suffix[i]=suffix[i+1]*a[i+1];
         }
         int result[]=new int[n];
         for(int i=0;i<n;i++){
            result[i]=prefix[i]*suffix[i];
         }
         for(int product:result){
            System.out.print(product+" ");
         }

    }
}
