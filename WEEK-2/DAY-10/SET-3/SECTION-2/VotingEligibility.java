import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age < 0) {
            System.out.println("Invalid Age");
        } else if (age >= 25) {
            System.out.println("Eligible to Vote");
            System.out.println("Eligible to Contest in Election");
        } else if (age >= 18) {
            System.out.println("Eligible to Vote");
            System.out.println("Not Eligible to Contest in Election");
        } else {
            System.out.println("Not Eligible to Vote");
            System.out.println("Not Eligible to Contest in Election");
        }
    }
}