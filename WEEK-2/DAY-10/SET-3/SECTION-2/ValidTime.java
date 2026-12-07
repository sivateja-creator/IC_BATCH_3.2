import java.util.Scanner;

public class ValidTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        int hours = sc.nextInt();

        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();

        if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59) {
            System.out.println("Valid Time");
        } else {
            System.out.println("Invalid Time");
        }
    }
}