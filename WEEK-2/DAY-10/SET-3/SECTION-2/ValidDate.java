import java.util.Scanner;

public class ValidDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int maxDays = 0;

        if (year <= 0 || month < 1 || month > 12) {
            System.out.println("Invalid Date");
        } else {
            if (month == 2) {
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                    maxDays = 29;
                } else {
                    maxDays = 28;
                }
            } else if (month == 4 || month == 6 || month == 9 || month == 11) {
                maxDays = 30;
            } else {
                maxDays = 31;
            }

            if (day >= 1 && day <= maxDays) {
                System.out.println("Valid Date");
            } else {
                System.out.println("Invalid Date");
            }
        }
    }
}