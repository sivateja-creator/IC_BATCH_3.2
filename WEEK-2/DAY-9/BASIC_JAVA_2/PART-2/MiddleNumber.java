import java.util.Scanner;
public class MiddleNumber{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a,b,c values:");
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=sc.nextInt();
    if((a>b && a<c) || (a<b && a>c))
    System.out.println("Middle number is a");
    else if((b>a && b<c) || (b<a && b>c))
    System.out.println("Middle number is b");
    else
    System.out.println("Middle number is c");
    }
}
