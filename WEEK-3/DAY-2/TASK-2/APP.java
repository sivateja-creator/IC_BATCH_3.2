import java.util.*;
public class APP{
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
System.out.println("Enter size of the array:");
int n=mg.nextInt();
if(n<=0){
    System.out.println("Invalid Array!");
    return;
}
int[] a=new int[n];
System.out.println("Enter array elements:");
for(int i=0;i<n;i++){
    a[i]=mg.nextInt();
}
System.out.println("All Possible Pairs:");
for(int i=0;i<n;i++)
{
    for(int j=0;j<n;j++){
        System.out.println("(" + a[i]+","+a[j] +")");
    }
}    }
}