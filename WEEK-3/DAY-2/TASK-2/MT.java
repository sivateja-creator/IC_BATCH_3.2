import java.util.*;
public class MT{
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
System.out.println("Enter n value:");
int n=mg.nextInt();
for(int i=1;i<=n;i++){
    System.out.println("Multiplication Table:"+i);
for(int j=1;j<=10;j++){
    System.out.println(i+"x"+j+"="+(i*j));
}
}
}
}
