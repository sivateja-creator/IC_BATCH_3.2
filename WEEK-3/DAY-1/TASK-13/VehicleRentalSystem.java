import java.util.Scanner;

class Vehicle {

    int vehicleNumber;
    String brand;
    double rentalPricePerDay;

    Vehicle(int vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    double calculateRental(int days) {
        return rentalPricePerDay * days;
    }

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price Per Day: Rs." + rentalPricePerDay);
    }
}

class Car extends Vehicle {

    int seatingCapacity;

    Car(int vehicleNumber, String brand, double rentalPricePerDay,
            int seatingCapacity) {

        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\nCar Details");
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}

class Bike extends Vehicle {

    int engineCC;

    Bike(int vehicleNumber, String brand, double rentalPricePerDay,
            int engineCC) {

        super(vehicleNumber, brand, rentalPricePerDay);
        this.engineCC = engineCC;
    }

    @Override
    double calculateRental(int days) {
        return rentalPricePerDay * days;
    }

    @Override
    void displayDetails() {
        System.out.println("\nBike Details");
        super.displayDetails();
        System.out.println("Engine Capacity: " + engineCC + " CC");
    }
}

class Bus extends Vehicle {

    int seatingCapacity;

    Bus(int vehicleNumber, String brand, double rentalPricePerDay,
            int seatingCapacity) {

        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 1000;
    }

    @Override
    void displayDetails() {
        System.out.println("\nBus Details");
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}

public class VehicleRentalSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Bus");

        System.out.print("Choose Vehicle Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Vehicle Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Rental Price Per Day: ");
        double price = sc.nextDouble();

        System.out.print("Enter Rental Days: ");
        int days = sc.nextInt();

        if (price <= 0 || days <= 0) {
            System.out.println("Invalid Price or Rental Days!");
            sc.close();
            return;
        }

        Vehicle vehicle = null;

        if (choice == 1) {

            System.out.print("Enter Seating Capacity: ");
            int seats = sc.nextInt();

            if (seats <= 0) {
                System.out.println("Invalid Seating Capacity!");
                sc.close();
                return;
            }

            vehicle = new Car(number, brand, price, seats);

        } else if (choice == 2) {

            System.out.print("Enter Engine CC: ");
            int cc = sc.nextInt();

            if (cc <= 0) {
                System.out.println("Invalid Engine Capacity!");
                sc.close();
                return;
            }

            vehicle = new Bike(number, brand, price, cc);

        } else if (choice == 3) {

            System.out.print("Enter Seating Capacity: ");
            int seats = sc.nextInt();

            if (seats <= 0) {
                System.out.println("Invalid Seating Capacity!");
                sc.close();
                return;
            }

            vehicle = new Bus(number, brand, price, seats);

        } else {
            System.out.println("Invalid Vehicle Type!");
            sc.close();
            return;
        }

        vehicle.displayDetails();

        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Charges: Rs."
                + vehicle.calculateRental(days));

        sc.close();
    }
}