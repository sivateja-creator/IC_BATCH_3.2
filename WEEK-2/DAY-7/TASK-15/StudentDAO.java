import java.sql.*;
import java.util.LinkedHashSet;

public class StudentDAO {

    public LinkedHashSet<String> getAllStudentNames() throws Exception {
        LinkedHashSet<String> names = new LinkedHashSet<>();

        String query = "SELECT student_name FROM students ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                names.add(rs.getString("student_name"));
            }
        }

        return names;
    }

    public void insertStudent(int id, String name, String department) throws Exception {
        String query = "INSERT INTO students VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);

            ps.executeUpdate();
            System.out.println("Student inserted successfully!");
        }
    }
}