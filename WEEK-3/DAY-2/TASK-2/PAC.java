import java.util.*;
public class PAC{
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
System.out.println("Enter n value:");
int n=mg.nextInt();
System.out.println("All Combinations:");
for(int i=1;i<=n;i++)
{
    for(int j=i+1;j<=n;j++){
        System.out.println("(" +i+","+j+")");
    }
}  
  }
}