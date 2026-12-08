import java.util.Scanner;
public class Postive {
    public static void main(String[] args){
        Scanner mg=new Scanner(System.in);
        System.out.print("Enter a number:");
        int a=mg.nextInt();
        if(a>0) System.out.println("positive");
        else if(a<0) System.out.println("Negative");
        else System.out.println("Zero");
    }
}
