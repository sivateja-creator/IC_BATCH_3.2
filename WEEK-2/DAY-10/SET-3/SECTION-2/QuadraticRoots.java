import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
        } else {
            double d = b * b - 4 * a * c;

            if (d > 0) {
                System.out.println("Two Distinct Real Roots");
            } else if (d == 0) {
                System.out.println("Two Equal Real Roots");
            } else {
                System.out.println("Imaginary Roots");
            }
        }
    }
}