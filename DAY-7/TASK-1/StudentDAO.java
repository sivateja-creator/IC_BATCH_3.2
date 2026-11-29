import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void insertStudent(Student s) throws Exception {
        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            ps.executeUpdate();
            System.out.println("Student inserted successfully!");
        }
    }

    public List<Student> displayAllStudents() throws Exception {
        List<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("studentId"),
                    rs.getString("studentName"),
                    rs.getInt("age"),
                    rs.getString("department"),
                    rs.getString("email")
                );

                students.add(s);
            }
        }

        return students;
    }
}