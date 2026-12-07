package dao;

import java.sql.*;
import java.util.ArrayList;
import model.Student;
import model.StudentMarks;
import util.DBConnection;

public class StudentDAO {

    public ArrayList<Student> getAllStudents() throws Exception {
        ArrayList<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                students.add(new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age")
                ));
            }
        }

        return students;
    }

    public ArrayList<StudentMarks> getAllMarks() throws Exception {
        ArrayList<StudentMarks> marksList = new ArrayList<>();

        String query = "SELECT * FROM marks";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                marksList.add(new StudentMarks(
                    rs.getInt("mark_id"),
                    rs.getInt("student_id"),
                    rs.getString("subject"),
                    rs.getInt("marks")
                ));
            }
        }

        return marksList;
    }

    public void insertStudent(Student student) throws Exception {
        String query = "INSERT INTO students VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getDepartment());
            ps.setInt(4, student.getAge());

            ps.executeUpdate();

            System.out.println("Student inserted successfully!");
        }
    }

    public void insertMarks(StudentMarks marks) throws Exception {
        String query = "INSERT INTO marks VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, marks.getMarkId());
            ps.setInt(2, marks.getStudentId());
            ps.setString(3, marks.getSubject());
            ps.setInt(4, marks.getMarks());

            ps.executeUpdate();

            System.out.println("Marks inserted successfully!");
        }
    }

    public boolean updateMarks(int markId, int newMarks) throws Exception {
        String query = "UPDATE marks SET marks = ? WHERE mark_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, newMarks);
            ps.setInt(2, markId);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int studentId) throws Exception {
        String query = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;
        }
    }
}