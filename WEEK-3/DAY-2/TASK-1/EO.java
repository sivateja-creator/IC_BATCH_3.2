import java.util.*;
public class EO{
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
int even=0;
int odd=0;
for(int i=0;i<n;i++){
    a[i]=mg.nextInt();
    if(a[i]%2==0){
        even++;
    }
    else{
        odd++;
    }
}
System.out.println("Even:"+even);
System.out.println("Odd:"+odd);
    }
}