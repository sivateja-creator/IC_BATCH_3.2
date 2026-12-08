import java.util.*;
public class DE{
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
System.out.println("Enter size of the array:");
int n=mg.nextInt();
int[] a=new int[n];
System.out.println("Enter array elements:");
for(int i=0;i<n;i++){
    a[i]=mg.nextInt();
}
boolean duplicate=false;
for(int i=0;i<n;i++){
    for(int j=i+1;j<n;j++){
      if(a[i]==a[j]){
      duplicate=true;
      break;
      }
    }
    if(duplicate){
        break;
    }
}
if(duplicate){
    System.out.println("Duplicate Elements Found!");
}
else{
    System.out.println("Not found!");
}

    }
}
