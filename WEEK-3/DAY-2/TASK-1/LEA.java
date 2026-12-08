import java.util.*;
public class LEA{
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
int largest=a[0];
for(int i=1;i<n;i++){
    if(a[i]>largest){
        largest=a[i];
    }
}
System.out.println("Largest:"+largest);
}
}