import java.util.Scanner;

public class ElectricityConsumptionAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int units;
        int total = 0;
        int highest = 0;
        int highestMonth = 0;

        for (int i = 1; i <= 6; i++) {

            System.out.print("Enter Month " + i + " Units: ");

            units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid Units!");
                sc.close();
                return;
            }

            total = total + units;

            if (units > highest) {

                highest = units;

                highestMonth = i;
            }
        }

        double average = total / 6.0;

        System.out.println("\n----- ELECTRICITY REPORT -----");

        System.out.println("Total Consumption: " + total + " Units");

        System.out.println("Average Consumption: " + average + " Units");

        System.out.println("Highest Consumption: " + highest + " Units");

        System.out.println("Highest Consumption Month: " + highestMonth);

        sc.close();
    }
}