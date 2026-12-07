import java.util.Scanner;

public class MonthDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.println("31 Days");
                break;

            case 4, 6, 9, 11:
                System.out.println("30 Days");
                break;

            case 2:
                System.out.println("28 Days");
                break;

            default:
                System.out.println("Invalid Month");
        }

        sc.close();
    }
}