import java.sql.*;
import java.util.*;

public class StudentDAO {

    Connection con = DBConnection.getConnection("student_db");

    public ArrayList<Student> getAllStudents() throws Exception {

        ArrayList<Student> list = new ArrayList<>();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {

            Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("email"),
                    rs.getString("department"),
                    rs.getDouble("marks"));

            list.add(s);
        }

        rs.close();
        st.close();

        return list;
    }

    public void insertStudent(Student s) throws Exception {

        String sql = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getStudentName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getMarks());

        ps.executeUpdate();

        System.out.println("Student Inserted Successfully!");

        ps.close();
    }

    public void close() throws Exception {
        con.close();
    }
}