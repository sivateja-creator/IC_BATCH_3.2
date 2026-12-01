import java.util.Scanner;
public class ValidTriangle{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a,b,c sides:");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
if(a>0 && b>0 && c>0 && a+b>c && a+c>b && b+c>a)
System.out.println("valid Triangle");
else
System.out.println("Not a valid Triangle");
sc.close();
}
}