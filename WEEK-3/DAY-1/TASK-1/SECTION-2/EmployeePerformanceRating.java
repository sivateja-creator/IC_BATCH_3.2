import java.util.Scanner;

public class EmployeePerformanceRating {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Performance Score: ");
        int score = sc.nextInt();

        if (score < 0 || score > 100) {

            System.out.println("Invalid Score!");

        } else if (score >= 90) {

            System.out.println("Employee Name: " + name);
            System.out.println("Rating: Excellent");

        } else if (score >= 75) {

            System.out.println("Employee Name: " + name);
            System.out.println("Rating: Good");

        } else if (score >= 50) {

            System.out.println("Employee Name: " + name);
            System.out.println("Rating: Average");

        } else {

            System.out.println("Employee Name: " + name);
            System.out.println("Rating: Needs Improvement");
        }

        sc.close();
    }
}