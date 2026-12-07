import java.util.Scanner;

public class StudentScholarshipEligibility {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Marks: ");
        double marks = sc.nextDouble();

        System.out.print("Enter Attendance Percentage: ");
        double attendance = sc.nextDouble();

        System.out.print("Enter Family Income: ");
        double income = sc.nextDouble();

        if (marks < 0 || marks > 100 ||
                attendance < 0 || attendance > 100 ||
                income < 0) {

            System.out.println("Invalid Input!");

        } else if (marks >= 85 && attendance >= 75 && income <= 250000) {

            System.out.println("Congratulations! Student is Eligible for Scholarship.");

        } else {

            System.out.println("Student is Not Eligible for Scholarship.");
        }

        sc.close();
    }
}