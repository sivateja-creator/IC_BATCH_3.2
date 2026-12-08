import java.util.*;

public class Task5EmployeePerformanceRanking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter employee scores:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long highest = Long.MIN_VALUE;
        long secondHighest = Long.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            if (arr[i] > highest) {

                secondHighest = highest;
                highest = arr[i];

            } else if (arr[i] < highest && arr[i] > secondHighest) {

                secondHighest = arr[i];
            }
        }

        if (secondHighest == Long.MIN_VALUE) {
            System.out.println("Second Highest Score Does Not Exist!");
        } else {
            System.out.println("Second Highest Score: " + secondHighest);
        }

        sc.close();
    }
}