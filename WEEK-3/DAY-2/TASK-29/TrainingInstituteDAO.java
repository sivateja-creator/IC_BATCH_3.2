import java.sql.*;
import java.math.BigDecimal;
import java.util.*;

public class TrainingInstituteDAO {

    Connection con = DBConnection.getConnection();

    public void insertStudent(Student s) throws Exception {

        String sql = "INSERT INTO students(student_name,email,phone,department) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getStudentName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getPhone());
        ps.setString(4, s.getDepartment());

        ps.executeUpdate();

        System.out.println("Student Inserted Successfully!");

        ps.close();
    }

    public void insertCourse(Course c) throws Exception {

        String sql = "INSERT INTO courses(course_name,course_fee,duration) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, c.getCourseName());
        ps.setBigDecimal(2, c.getCourseFee());
        ps.setInt(3, c.getDuration());

        ps.executeUpdate();

        System.out.println("Course Inserted Successfully!");

        ps.close();
    }

    public ArrayList<Student> getAllStudents() throws Exception {

        ArrayList<Student> list = new ArrayList<>();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {

            Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"));

            list.add(s);
        }

        rs.close();
        st.close();

        return list;
    }

    public HashMap<Integer, Course> getAllCourses() throws Exception {

        HashMap<Integer, Course> map = new HashMap<>();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM courses");

        while (rs.next()) {

            Course c = new Course(
                    rs.getInt("course_id"),
                    rs.getString("course_name"),
                    rs.getBigDecimal("course_fee"),
                    rs.getInt("duration"));

            map.put(c.getCourseId(), c);
        }

        rs.close();
        st.close();

        return map;
    }

    public Student searchStudent(int id) throws Exception {

        String sql = "SELECT * FROM students WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Student s = null;

        if (rs.next()) {

            s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"));
        }

        rs.close();
        ps.close();

        return s;
    }

    public void updateStudent(Student s) throws Exception {

        String sql = "UPDATE students SET student_name=?,email=?,phone=?,department=? WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getStudentName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getPhone());
        ps.setString(4, s.getDepartment());
        ps.setInt(5, s.getStudentId());

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Student Updated Successfully!" : "Student Not Found!");

        ps.close();
    }

    public void deleteStudent(int id) throws Exception {

        String sql = "DELETE FROM students WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Student Deleted Successfully!" : "Student Not Found!");

        ps.close();
    }

    public void enrollStudent(Enrollment e) throws Exception {

        String sql = "INSERT INTO enrollments(student_id,course_id,amount_paid,enrollment_status) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, e.getStudentId());
        ps.setInt(2, e.getCourseId());
        ps.setBigDecimal(3, e.getAmountPaid());
        ps.setString(4, e.getEnrollmentStatus());

        ps.executeUpdate();

        System.out.println("Student Enrolled Successfully!");

        ps.close();
    }

    public void displayEnrolledStudents() throws Exception {

        String sql = "SELECT s.student_id,s.student_name,c.course_name,e.amount_paid,e.enrollment_status " +
                "FROM enrollments e " +
                "JOIN students s ON e.student_id=s.student_id " +
                "JOIN courses c ON e.course_id=c.course_id";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("----------------------------");
            System.out.println("Student ID: " + rs.getInt("student_id"));
            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Course: " + rs.getString("course_name"));
            System.out.println("Amount Paid: " + rs.getBigDecimal("amount_paid"));
            System.out.println("Status: " + rs.getString("enrollment_status"));
        }

        if (!found) {
            System.out.println("No Enrollments Found!");
        }

        rs.close();
        st.close();
    }

    public void displayPendingFees() throws Exception {

        String sql = "SELECT s.student_name,c.course_name,c.course_fee,e.amount_paid," +
                "(c.course_fee-e.amount_paid) AS pending_fee " +
                "FROM enrollments e " +
                "JOIN students s ON e.student_id=s.student_id " +
                "JOIN courses c ON e.course_id=c.course_id " +
                "WHERE e.amount_paid<c.course_fee";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("----------------------------");
            System.out.println("Student: " + rs.getString("student_name"));
            System.out.println("Course: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + rs.getBigDecimal("course_fee"));
            System.out.println("Amount Paid: " + rs.getBigDecimal("amount_paid"));
            System.out.println("Pending Fee: " + rs.getBigDecimal("pending_fee"));
        }

        if (!found) {
            System.out.println("No Pending Fees!");
        }

        rs.close();
        st.close();
    }

    public void displayCourseCollection() throws Exception {

        String sql = "SELECT c.course_name,SUM(e.amount_paid) AS total_collected " +
                "FROM courses c " +
                "LEFT JOIN enrollments e ON c.course_id=e.course_id " +
                "GROUP BY c.course_id,c.course_name";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            System.out.println("----------------------------");
            System.out.println("Course: " + rs.getString("course_name"));

            BigDecimal total = rs.getBigDecimal("total_collected");

            System.out.println("Total Collected: " +
                    (total == null ? BigDecimal.ZERO : total));
        }

        rs.close();
        st.close();
    }

    public void transferEnrollmentPayment(int enrollmentId, BigDecimal amount) throws Exception {

        String selectSQL = "SELECT e.amount_paid,c.course_fee " +
                "FROM enrollments e " +
                "JOIN courses c ON e.course_id=c.course_id " +
                "WHERE e.enrollment_id=? FOR UPDATE";

        String updateSQL = "UPDATE enrollments SET amount_paid=?, enrollment_status=? WHERE enrollment_id=?";

        try {

            con.setAutoCommit(false);

            PreparedStatement select = con.prepareStatement(selectSQL);

            select.setInt(1, enrollmentId);

            ResultSet rs = select.executeQuery();

            if (!rs.next()) {
                throw new Exception("Enrollment Not Found!");
            }

            BigDecimal oldPaid = rs.getBigDecimal("amount_paid");
            BigDecimal fee = rs.getBigDecimal("course_fee");

            BigDecimal newPaid = oldPaid.add(amount);

            if (amount.compareTo(BigDecimal.ZERO) <= 0 || newPaid.compareTo(fee) > 0) {
                throw new Exception("Invalid Payment Amount!");
            }

            String status = newPaid.compareTo(fee) >= 0 ? "Completed" : "Pending";

            PreparedStatement update = con.prepareStatement(updateSQL);

            update.setBigDecimal(1, newPaid);
            update.setString(2, status);
            update.setInt(3, enrollmentId);

            int rows = update.executeUpdate();

            if (rows == 0) {
                throw new Exception("Payment Update Failed!");
            }

            con.commit();

            System.out.println("Payment Updated Successfully!");

            rs.close();
            select.close();
            update.close();

        } catch (Exception e) {

            con.rollback();

            System.out.println("Transaction Failed: " + e.getMessage());
            System.out.println("Transaction Rolled Back!");

        } finally {
            con.setAutoCommit(true);
        }
    }

    public void close() throws Exception {

        if (con != null) {
            con.close();
        }
    }
}