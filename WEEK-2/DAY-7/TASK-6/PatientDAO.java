import java.sql.*;

public class PatientDAO {

    public void registerPatient(Patient p) throws Exception {
        String query = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            ps.executeUpdate();
            System.out.println("Patient registered successfully!");
        }
    }

    public void displayAllPatients() throws Exception {
        String query = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Patient p = createPatient(rs);
                p.displayDetails();
            }
        }
    }

    public void searchPatient(int id) throws Exception {
        String query = "SELECT * FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Patient p = createPatient(rs);
                    p.displayDetails();
                } else {
                    System.out.println("Patient not found!");
                }
            }
        }
    }

    public void updateDoctor(int id, String doctorName) throws Exception {
        String query = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, doctorName);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Doctor assignment updated!");
                searchPatient(id);
            } else {
                System.out.println("Patient not found!");
            }
        }
    }

    public void deletePatient(int id) throws Exception {
        String query = "DELETE FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient not found!");
            }
        }
    }

    private Patient createPatient(ResultSet rs) throws Exception {
        return new Patient(
            rs.getInt("patientId"),
            rs.getString("patientName"),
            rs.getInt("age"),
            rs.getString("disease"),
            rs.getString("doctorName"),
            rs.getDouble("consultationFee")
        );
    }
}