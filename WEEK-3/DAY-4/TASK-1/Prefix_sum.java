import java.util.*;
public class Prefix_sum{
  public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int []a=new int[sc.nextInt()];
int prefix[]=new int[a.length];
System.out.print("Enter Array Elements:");
for(int i=0;i<a.length;i++){
  a[i]=sc.nextInt();
}
  prefix[0]=a[0];

for(int i=1;i<a.length;i++){
  prefix[i]=prefix[i-1]+a[i];
}
System.out.println(Arrays.toString(prefix));
  }
}