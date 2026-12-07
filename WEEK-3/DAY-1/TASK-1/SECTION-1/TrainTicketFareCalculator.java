import java.util.Scanner;

public class TrainTicketFareCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Passenger Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Distance in KM: ");
        double distance = sc.nextDouble();

        System.out.println("\n1. Sleeper");
        System.out.println("2. AC");
        System.out.println("3. General");

        System.out.print("Select Class: ");
        int choice = sc.nextInt();

        double rate = 0;

        if (age < 0 || distance <= 0) {

            System.out.println("Invalid Input!");

        } else {

            switch (choice) {

                case 1:
                    rate = 1.50;
                    break;

                case 2:
                    rate = 3.00;
                    break;

                case 3:
                    rate = 0.75;
                    break;

                default:
                    System.out.println("Invalid Class!");
                    sc.close();
                    return;
            }

            double fare = distance * rate;
            double discount = 0;

            if (age < 5) {
                discount = fare;
            } else if (age <= 11) {
                discount = fare * 0.50;
            } else if (age >= 60) {
                discount = fare * 0.40;
            }

            double finalFare = fare - discount;

            System.out.println("\n----- TICKET DETAILS -----");

            System.out.println("Age: " + age);
            System.out.println("Distance: " + distance + " KM");
            System.out.println("Base Fare: Rs." + fare);
            System.out.println("Discount: Rs." + discount);
            System.out.println("Final Fare: Rs." + finalFare);
        }

        sc.close();
    }
}