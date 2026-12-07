import java.util.Scanner;

public class StrongNumberInRange {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Starting Number: ");
        int start = sc.nextInt();

        System.out.print("Enter Ending Number: ");
        int end = sc.nextInt();

        if (start < 0 || end < start) {
            System.out.println("Invalid Range!");
        } else {

            System.out.println("Strong Numbers:");

            for (int i = start; i <= end; i++) {

                int temp = i;
                int sum = 0;

                do {

                    int digit = temp % 10;

                    int fact = 1;

                    for (int j = 1; j <= digit; j++) {
                        fact = fact * j;
                    }

                    sum = sum + fact;

                    temp = temp / 10;

                } while (temp > 0);

                if (sum == i) {
                    System.out.println(i);
                }
            }
        }

        sc.close();
    }
}