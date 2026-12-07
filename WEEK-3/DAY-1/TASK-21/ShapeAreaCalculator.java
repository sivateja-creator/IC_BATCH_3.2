import java.util.Scanner;

class Shape {

    double area() {
        return 0;
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("SHAPE AREA CALCULATOR");

        System.out.println("\n1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Choose Shape: ");
        int choice = sc.nextInt();

        Shape shape = null;

        if (choice == 1) {

            System.out.print("Enter Radius: ");
            double radius = sc.nextDouble();

            if (radius <= 0) {
                System.out.println("Invalid Radius!");
                sc.close();
                return;
            }

            shape = new Circle(radius);

        } else if (choice == 2) {

            System.out.print("Enter Length: ");
            double length = sc.nextDouble();

            System.out.print("Enter Breadth: ");
            double breadth = sc.nextDouble();

            if (length <= 0 || breadth <= 0) {
                System.out.println("Invalid Dimensions!");
                sc.close();
                return;
            }

            shape = new Rectangle(length, breadth);

        } else if (choice == 3) {

            System.out.print("Enter Base: ");
            double base = sc.nextDouble();

            System.out.print("Enter Height: ");
            double height = sc.nextDouble();

            if (base <= 0 || height <= 0) {
                System.out.println("Invalid Dimensions!");
                sc.close();
                return;
            }

            shape = new Triangle(base, height);

        } else {

            System.out.println("Invalid Shape Choice!");
            sc.close();
            return;
        }

        System.out.println("\nArea = " + shape.area());

        sc.close();
    }
}