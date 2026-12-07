import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        try {
            while (true) {
                System.out.println("\n--- Vehicle Rental Management ---");
                System.out.println("1. Add Car");
                System.out.println("2. Add Bike");
                System.out.println("3. Add Truck");
                System.out.println("4. Display Available Vehicles");
                System.out.println("5. Search Vehicle");
                System.out.println("6. Rent Vehicle");
                System.out.println("7. Calculate Rental Charges");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                    case 2:
                    case 3:
                        System.out.print("Enter Vehicle ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Vehicle Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Rent Per Day: ");
                        double rent = sc.nextDouble();

                        if (rent < 0) {
                            System.out.println("Invalid rental amount!");
                            break;
                        }

                        Vehicle vehicle;

                        if (choice == 1) {
                            vehicle = new Car(id, name, rent, "Available");
                            dao.insertVehicle(vehicle, "Car");
                        } else if (choice == 2) {
                            vehicle = new Bike(id, name, rent, "Available");
                            dao.insertVehicle(vehicle, "Bike");
                        } else {
                            vehicle = new Truck(id, name, rent, "Available");
                            dao.insertVehicle(vehicle, "Truck");
                        }
                        break;

                    case 4:
                        dao.displayAvailableVehicles();
                        break;

                    case 5:
                        System.out.print("Enter Vehicle ID: ");
                        id = sc.nextInt();
                        dao.searchVehicle(id);
                        break;

                    case 6:
                        System.out.print("Enter Vehicle ID: ");
                        id = sc.nextInt();
                        dao.updateAvailability(id);
                        break;

                    case 7:
                        System.out.print("Enter Vehicle ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter Rental Days: ");
                        int days = sc.nextInt();

                        if (days <= 0) {
                            System.out.println("Invalid number of days!");
                            break;
                        }

                        dao.calculateRentalCharges(id, days);
                        break;

                    case 8:
                        System.out.println("Vehicle Rental System Closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}