import java.util.*;

class Movie {

    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    public Movie(String movieName, double ticketPrice, int availableSeats, int bookedSeats) {

        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
        this.bookedSeats = bookedSeats;
    }

    void bookTickets(int tickets) {

        if (tickets <= 0) {
            System.out.println("Invalid ticket quantity!");
        }
        else if (tickets <= availableSeats) {

            bookedSeats = bookedSeats + tickets;
            availableSeats = availableSeats - tickets;

            System.out.println("Tickets booked successfully!");
            System.out.println("Total Amount: " + (tickets * ticketPrice));
        }
        else {
            System.out.println("Sorry! Not enough seats available.");
        }
    }

    void cancelTickets(int tickets) {

        if (tickets <= 0) {
            System.out.println("Invalid ticket quantity!");
        }
        else if (tickets <= bookedSeats) {

            bookedSeats = bookedSeats - tickets;
            availableSeats = availableSeats + tickets;

            System.out.println("Tickets cancelled successfully!");
        }
        else {
            System.out.println("Invalid cancellation! Not enough booked tickets.");
        }
    }

    void displaySeats() {

        System.out.println("\n----- MOVIE DETAILS -----");

        System.out.println("Movie Name: " + movieName);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: " + bookedSeats);

        System.out.println("-------------------------");
    }
}

public class MovieTicketBooking {

    public static void main(String args[]) {

        Movie m1 = new Movie("Pushpa 2", 200, 100, 0);

        m1.displaySeats();

        m1.bookTickets(5);

        m1.displaySeats();

        m1.cancelTickets(2);

        m1.displaySeats();

        m1.bookTickets(200);

        m1.displaySeats();
    }
}