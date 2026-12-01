import java.util.Scanner;
public class Remainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        int a= sc.nextInt();
        System.out.print("Enter b value: ");
        int b= sc.nextInt();
        int remainder=a%b;
        System.out.println("Remainder:"+remainder);

    }
}