import java.util.Scanner;

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double multiply(int a, double b) {
        return a * b;
    }
}

public class CalculatorApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Calculator cal = new Calculator();

        System.out.println("CALCULATOR APPLICATION");

        System.out.println("\nADDITION");

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum of two integers: " + cal.add(a, b));

        System.out.print("\nEnter three integers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        System.out.println("Sum of three integers: " + cal.add(x, y, z));

        System.out.print("\nEnter two double numbers: ");
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();

        System.out.println("Sum of two doubles: " + cal.add(d1, d2));

        System.out.print("\nEnter one integer and one double: ");
        int num1 = sc.nextInt();
        double num2 = sc.nextDouble();

        System.out.println("Sum of different data types: " + cal.add(num1, num2));

        System.out.println("\nMULTIPLICATION");

        System.out.print("Enter two integers: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();

        System.out.println("Product of two integers: " + cal.multiply(m1, m2));

        System.out.print("\nEnter three integers: ");
        int p1 = sc.nextInt();
        int p2 = sc.nextInt();
        int p3 = sc.nextInt();

        System.out.println("Product of three integers: " + cal.multiply(p1, p2, p3));

        System.out.print("\nEnter two double numbers: ");
        double q1 = sc.nextDouble();
        double q2 = sc.nextDouble();

        System.out.println("Product of two doubles: " + cal.multiply(q1, q2));

        System.out.print("\nEnter one integer and one double: ");
        int r1 = sc.nextInt();
        double r2 = sc.nextDouble();

        System.out.println("Product of different data types: " + cal.multiply(r1, r2));

        sc.close();
    }
}