import java.util.Scanner;
public class TriangleType {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the three sides of triangle"); 
    int a=sc.nextInt();
    int b=sc.nextInt(); 
    int c=sc.nextInt();
    if(a>0 && b>0 && c>0 && a+b>c && b+c>a && c+a>b) 
    {
    if(a==b && b==c){
        System.out.println("Equilateral triangle");
    }
    else if(a==b || b==c || c==a)
    {
        System.out.println("Isosceles");
    }
    else{
        System.out.println("Scalene");
    }
    }
    else{
        System.out.println("Invalid triangle");
    }

}
}