import java.util.Scanner;

public class CinemaTicketBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("MOVIE TYPES");
        System.out.println("1. 2D");
        System.out.println("2. 3D");
        System.out.println("3. IMAX");

        System.out.print("Select Movie Type: ");
        int movie = sc.nextInt();

        System.out.println("\nSEAT CATEGORIES");
        System.out.println("1. Regular");
        System.out.println("2. Premium");
        System.out.println("3. Recliner");

        System.out.print("Select Seat Category: ");
        int seat = sc.nextInt();

        System.out.print("Enter Number of Tickets: ");
        int tickets = sc.nextInt();

        double moviePrice = 0;
        double seatPrice = 0;

        if (tickets <= 0) {

            System.out.println("Invalid Ticket Count!");

        } else {

            switch (movie) {

                case 1:
                    moviePrice = 150;
                    break;

                case 2:
                    moviePrice = 250;
                    break;

                case 3:
                    moviePrice = 400;
                    break;

                default:
                    System.out.println("Invalid Movie Type!");
                    sc.close();
                    return;
            }

            switch (seat) {

                case 1:
                    seatPrice = 0;
                    break;

                case 2:
                    seatPrice = 100;
                    break;

                case 3:
                    seatPrice = 200;
                    break;

                default:
                    System.out.println("Invalid Seat Category!");
                    sc.close();
                    return;
            }

            double total = (moviePrice + seatPrice) * tickets;

            System.out.println("\n----- BOOKING DETAILS -----");

            System.out.println("Movie Price: Rs." + moviePrice);
            System.out.println("Seat Extra Charge: Rs." + seatPrice);
            System.out.println("Number of Tickets: " + tickets);
            System.out.println("Total Amount: Rs." + total);
        }

        sc.close();
    }
}