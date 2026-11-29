import java.sql.*;

public class VehicleDAO {

    public void insertVehicle(Vehicle vehicle, String type) throws Exception {
        String query = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, vehicle.getVehicleId());
            ps.setString(2, vehicle.getVehicleName());
            ps.setString(3, type);
            ps.setDouble(4, vehicle.getRentPerDay());
            ps.setString(5, vehicle.getAvailability());

            ps.executeUpdate();
            System.out.println("Vehicle added successfully!");
        }
    }

    public void displayAvailableVehicles() throws Exception {
        String query = "SELECT * FROM vehicles WHERE availability = 'Available'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {
                displayVehicle(rs);
                found = true;
            }

            if (!found) {
                System.out.println("No available vehicles!");
            }
        }
    }

    public void searchVehicle(int id) throws Exception {
        String query = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    displayVehicle(rs);
                } else {
                    System.out.println("Vehicle not found!");
                }
            }
        }
    }

    public void updateAvailability(int id) throws Exception {
        String query = "UPDATE vehicles SET availability = 'Rented' WHERE vehicleId = ? AND availability = 'Available'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle rented successfully!");
            } else {
                System.out.println("Vehicle not found or already rented!");
            }
        }
    }

    public void calculateRentalCharges(int id, int days) throws Exception {
        String query = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int vehicleId = rs.getInt("vehicleId");
                    String name = rs.getString("vehicleName");
                    String type = rs.getString("vehicleType");
                    double rent = rs.getDouble("rentPerDay");
                    String availability = rs.getString("availability");

                    Vehicle vehicle;

                    if (type.equalsIgnoreCase("Car")) {
                        vehicle = new Car(vehicleId, name, rent, availability);
                    } else if (type.equalsIgnoreCase("Bike")) {
                        vehicle = new Bike(vehicleId, name, rent, availability);
                    } else if (type.equalsIgnoreCase("Truck")) {
                        vehicle = new Truck(vehicleId, name, rent, availability);
                    } else {
                        System.out.println("Invalid vehicle type!");
                        return;
                    }

                    System.out.println("Vehicle Name: " + name);
                    System.out.println("Vehicle Type: " + type);
                    System.out.println("Rental Days: " + days);
                    System.out.println("Total Rental Charges: " + vehicle.calculateRent(days));
                } else {
                    System.out.println("Vehicle not found!");
                }
            }
        }
    }

    private void displayVehicle(ResultSet rs) throws Exception {
        System.out.println("\nVehicle ID: " + rs.getInt("vehicleId"));
        System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
        System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
        System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
        System.out.println("Availability: " + rs.getString("availability"));
        System.out.println("---------------------------");
    }
}