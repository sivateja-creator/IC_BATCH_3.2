import java.util.Scanner;

public class S3Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter days: ");
        int days = sc.nextInt();

        System.out.print("Enter hours: ");
        int hours = sc.nextInt();

        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();

        int total = days * 86400 + hours * 3600 + minutes * 60;

        System.out.println("Total Seconds: " + total);
    }
}