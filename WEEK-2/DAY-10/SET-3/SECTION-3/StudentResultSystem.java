import java.util.Scanner;

public class StudentResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of Subject 1: ");
        int a = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        int b = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        int c = sc.nextInt();

        int total = a + b + c;
        double average = total / 3.0;

        System.out.println("1. Total Marks");
        System.out.println("2. Average Marks");
        System.out.println("3. Grade");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Total Marks: " + total);
                break;

            case 2:
                System.out.println("Average Marks: " + average);
                break;

            case 3:
                if (average >= 90) {
                    System.out.println("Grade: A");
                } else if (average >= 75) {
                    System.out.println("Grade: B");
                } else if (average >= 50) {
                    System.out.println("Grade: C");
                } else {
                    System.out.println("Grade: Fail");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}