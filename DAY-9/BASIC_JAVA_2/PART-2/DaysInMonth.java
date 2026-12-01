import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if (year <= 0) {
            System.out.println("Invalid Year");
        } else if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("February has 29 days");
            } else {
                System.out.println("February has 28 days");
            }
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println("Month has 30 days");
        } else if (month >= 1 && month <= 12) {
            System.out.println("Month has 31 days");
        } else {
            System.out.println("Invalid Month");
        }

        sc.close();
    }
}