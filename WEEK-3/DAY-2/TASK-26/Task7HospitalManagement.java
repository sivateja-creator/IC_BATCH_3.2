import java.sql.*;
import java.util.*;

public class Task7HospitalManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("hospital_db");

        if (con == null)
            return;

        int choice;

        try {
            do {
                System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
                System.out.println("1. Register Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Update Doctor and Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Search Patients by Doctor");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Doctor Name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Consultation Fee: ");
                        double fee = sc.nextDouble();

                        if (age <= 0 || fee < 0) {
                            System.out.println("Invalid Patient Details!");
                            break;
                        }

                        String sql = "INSERT INTO patients(patient_name, age, disease, doctor_name, consultation_fee) VALUES(?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setString(3, disease);
                        ps.setString(4, doctor);
                        ps.setDouble(5, fee);

                        if (ps.executeUpdate() > 0) {
                            System.out.println("Patient Registered Successfully!");
                        }

                        ps.close();
                        break;

                    case 2:
                        displayPatients(con, null);
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        ps = con.prepareStatement(
                                "SELECT * FROM patients WHERE patient_id=?");

                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            showPatient(rs);
                        } else {
                            System.out.println("Patient Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Enter Patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("New Doctor Name: ");
                        doctor = sc.nextLine();

                        System.out.print("New Consultation Fee: ");
                        fee = sc.nextDouble();

                        if (fee < 0) {
                            System.out.println("Invalid Fee!");
                            break;
                        }

                        ps = con.prepareStatement(
                                "UPDATE patients SET doctor_name=?, consultation_fee=? WHERE patient_id=?");

                        ps.setString(1, doctor);
                        ps.setDouble(2, fee);
                        ps.setInt(3, id);

                        int rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Patient Details Updated!" : "Patient Not Found!");

                        ps.close();
                        break;

                    case 5:
                        System.out.print("Enter Patient ID: ");
                        id = sc.nextInt();

                        ps = con.prepareStatement(
                                "DELETE FROM patients WHERE patient_id=?");

                        ps.setInt(1, id);

                        rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Patient Deleted Successfully!" : "Patient Not Found!");

                        ps.close();
                        break;

                    case 6:
                        System.out.print("Enter Doctor Name: ");
                        doctor = sc.nextLine();

                        displayPatients(con, doctor);
                        break;

                    case 7:
                        System.out.println("Hospital System Closed!");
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

    static void displayPatients(Connection con, String doctor) throws Exception {

        String sql = doctor == null ? "SELECT * FROM patients" : "SELECT * FROM patients WHERE doctor_name=?";

        PreparedStatement ps = con.prepareStatement(sql);

        if (doctor != null) {
            ps.setString(1, doctor);
        }

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\n===== PATIENT RECORDS =====");

        while (rs.next()) {
            found = true;
            showPatient(rs);
        }

        if (!found) {
            System.out.println("No Patient Records Found!");
        }

        rs.close();
        ps.close();
    }

    static void showPatient(ResultSet rs) throws Exception {

        System.out.println("--------------------");
        System.out.println("Patient ID: " + rs.getInt("patient_id"));
        System.out.println("Name: " + rs.getString("patient_name"));
        System.out.println("Age: " + rs.getInt("age"));
        System.out.println("Disease: " + rs.getString("disease"));
        System.out.println("Doctor: " + rs.getString("doctor_name"));
        System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
    }
}