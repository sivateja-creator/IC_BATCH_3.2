import java.util.Scanner;

public class AreaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Square");
        System.out.println("2. Circle");
        System.out.println("3. Rectangle");
        System.out.println("4. Trapezium");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        double area;

        switch (choice) {
            case 1:
                System.out.print("Enter side: ");
                double side = sc.nextDouble();
                area = side * side;
                System.out.println("Area of Square: " + area);
                break;

            case 2:
                System.out.print("Enter radius: ");
                double radius = sc.nextDouble();
                area = 3.14 * radius * radius;
                System.out.println("Area of Circle: " + area);
                break;

            case 3:
                System.out.print("Enter length: ");
                double length = sc.nextDouble();

                System.out.print("Enter breadth: ");
                double breadth = sc.nextDouble();

                area = length * breadth;
                System.out.println("Area of Rectangle: " + area);
                break;

            case 4:
                System.out.print("Enter first parallel side: ");
                double a = sc.nextDouble();

                System.out.print("Enter second parallel side: ");
                double b = sc.nextDouble();

                System.out.print("Enter height: ");
                double height = sc.nextDouble();

                area = 0.5 * (a + b) * height;
                System.out.println("Area of Trapezium: " + area);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}