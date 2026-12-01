import java.util.Scanner;
public class SquarePerimeter{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter side:");
        int side=sc.nextInt();
        int perimeter=4*side;
        System.out.println("perimeter of a square:"+perimeter);
    }
}
