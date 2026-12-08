import java.util.*;
public class SOE{
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
System.out.println("Enter size of the array:");
int n=mg.nextInt();
if(n==0){
    System.out.println("Invalid Array!");
    return;
}
int sum=0;
int[] a=new int[n];
System.out.println("Enter array elements:");
for(int i=0;i<n;i++){
    a[i]=mg.nextInt(); 
sum=sum+a[i];
}
System.out.println("Sum:"+sum);
    }
}