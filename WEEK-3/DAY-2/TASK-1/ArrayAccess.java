import java.util.*;
public class ArrayAccess{
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
System.out.println("Enter size of the array:");
int n=mg.nextInt();
if(n==0){
    System.out.println("Invalid Array!");
    return;
}
int[] a=new int[n];
System.out.println("Enter array elements:");
for(int i=0;i<n;i++){
    a[i]=mg.nextInt(); 
}
System.out.println("Fiest Element:"+a[0]);
System.out.println("Middle Element:"+a[n/2]);
System.out.println("Last Element:"+a[n-1]);
    }
}