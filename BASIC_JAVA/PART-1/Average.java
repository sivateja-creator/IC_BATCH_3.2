import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sum = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter number: ");
            sum += sc.nextDouble();
        }

        System.out.println("Average: " + (sum / 5));
    }
}