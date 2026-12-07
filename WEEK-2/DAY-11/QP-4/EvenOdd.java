import java.util.*;
public class EvenOdd {
    public static void main(String[] args){
Scanner og=new Scanner(System.in);
System.out.print("Enter n value:");
int n=og.nextInt();
 String even=(n%2==0)?"Even":"odd";
 System.out.println("Result:"+even);
    }
}
