import java.sql.*;
import java.util.*;

public class Task10VehicleService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("vehicle_db");

        if (con == null)
            return;

        int choice;

        try {
            do {
                System.out.println("\n===== VEHICLE SERVICE MANAGEMENT =====");
                System.out.println("1. Register Service");
                System.out.println("2. Display All Services");
                System.out.println("3. Search by Vehicle Number");
                System.out.println("4. Update Service Status");
                System.out.println("5. Update Service Charge");
                System.out.println("6. Delete Completed Services");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Vehicle Number: ");
                        String number = sc.nextLine();

                        System.out.print("Vehicle Model: ");
                        String model = sc.nextLine();

                        System.out.print("Service Type: ");
                        String type = sc.nextLine();

                        System.out.print("Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();

                        if (charge < 0) {
                            System.out.println("Invalid Service Charge!");
                            break;
                        }

                        String sql = "INSERT INTO vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) VALUES(?,?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setString(1, name);
                        ps.setString(2, number);
                        ps.setString(3, model);
                        ps.setString(4, type);
                        ps.setDouble(5, charge);
                        ps.setString(6, "Pending");

                        ps.executeUpdate();

                        System.out.println("Service Registered Successfully!");

                        ps.close();
                        break;

                    case 2:
                        displayServices(con);
                        break;

                    case 3:
                        System.out.print("Enter Vehicle Number: ");
                        number = sc.nextLine();

                        ps = con.prepareStatement(
                                "SELECT * FROM vehicle_services WHERE vehicle_number=?");

                        ps.setString(1, number);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;
                            showService(rs);
                        }

                        if (!found) {
                            System.out.println("Vehicle Service Record Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Enter Service ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Status: ");
                        String status = sc.nextLine();

                        ps = con.prepareStatement(
                                "UPDATE vehicle_services SET service_status=? WHERE service_id=?");

                        ps.setString(1, status);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Service Status Updated!" : "Service ID Not Found!");

                        ps.close();
                        break;

                    case 5:
                        System.out.print("Enter Service ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Service Charge: ");
                        charge = sc.nextDouble();

                        if (charge < 0) {
                            System.out.println("Invalid Charge!");
                            break;
                        }

                        ps = con.prepareStatement(
                                "UPDATE vehicle_services SET service_charge=? WHERE service_id=?");

                        ps.setDouble(1, charge);
                        ps.setInt(2, id);

                        rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Service Charge Updated!" : "Service ID Not Found!");

                        ps.close();
                        break;

                    case 6:
                        ps = con.prepareStatement(
                                "DELETE FROM vehicle_services WHERE LOWER(service_status)='completed'");

                        rows = ps.executeUpdate();

                        System.out.println("Completed Service Records Deleted: " + rows);

                        ps.close();
                        break;

                    case 7:
                        System.out.println("Vehicle Service System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    static void displayServices(Connection con) throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM vehicle_services");

        boolean found = false;

        System.out.println("\n===== VEHICLE SERVICE RECORDS =====");

        while (rs.next()) {
            found = true;
            showService(rs);
        }

        if (!found) {
            System.out.println("No Service Records Found!");
        }

        rs.close();
        st.close();
    }

    static void showService(ResultSet rs) throws Exception {

        System.out.println("--------------------");
        System.out.println("Service ID: " + rs.getInt("service_id"));
        System.out.println("Customer: " + rs.getString("customer_name"));
        System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
        System.out.println("Model: " + rs.getString("vehicle_model"));
        System.out.println("Service Type: " + rs.getString("service_type"));
        System.out.println("Service Charge: " + rs.getDouble("service_charge"));
        System.out.println("Status: " + rs.getString("service_status"));
    }
}