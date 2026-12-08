import java.util.*;
import java.math.BigDecimal;

public class TrainingInstituteService {

    TrainingInstituteDAO dao = new TrainingInstituteDAO();

    ArrayList<Student> students = new ArrayList<>();

    HashMap<Integer, Course> courses = new HashMap<>();

    public void refreshStudents() throws Exception {
        students = dao.getAllStudents();
    }

    public void refreshCourses() throws Exception {
        courses = dao.getAllCourses();
    }

    public void addStudent(Student s) throws Exception {
        dao.insertStudent(s);
        refreshStudents();
    }

    public void addCourse(Course c) throws Exception {
        dao.insertCourse(c);
        refreshCourses();
    }

    public void displayStudents() throws Exception {

        refreshStudents();

        for (Student s : students) {
            s.display();
        }

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
        }
    }

    public void displayCourses() throws Exception {

        refreshCourses();

        for (Course c : courses.values()) {
            c.display();
        }

        if (courses.isEmpty()) {
            System.out.println("No Courses Found!");
        }
    }

    public void searchStudent(int id) throws Exception {

        Student s = dao.searchStudent(id);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    public void updateStudent(Student s) throws Exception {
        dao.updateStudent(s);
        refreshStudents();
    }

    public void deleteStudent(int id) throws Exception {
        dao.deleteStudent(id);
        refreshStudents();
    }

    public void enrollStudent(Enrollment e) throws Exception {

        refreshStudents();
        refreshCourses();

        if (!courses.containsKey(e.getCourseId())) {
            System.out.println("Course Not Found!");
            return;
        }

        boolean studentFound = false;

        for (Student s : students) {
            if (s.getStudentId() == e.getStudentId()) {
                studentFound = true;
                break;
            }
        }

        if (!studentFound) {
            System.out.println("Student Not Found!");
            return;
        }

        BigDecimal fee = courses.get(e.getCourseId()).getCourseFee();

        if (e.getAmountPaid().compareTo(BigDecimal.ZERO) < 0 ||
                e.getAmountPaid().compareTo(fee) > 0) {

            System.out.println("Invalid Amount Paid!");
            return;
        }

        String status = e.getAmountPaid().compareTo(fee) >= 0 ? "Completed" : "Pending";

        Enrollment newEnrollment = new Enrollment(
                e.getStudentId(),
                e.getCourseId(),
                e.getAmountPaid(),
                status);

        dao.enrollStudent(newEnrollment);
    }

    public void displayEnrollments() throws Exception {
        dao.displayEnrolledStudents();
    }

    public void displayPendingFees() throws Exception {
        dao.displayPendingFees();
    }

    public void displayCourseCollection() throws Exception {
        dao.displayCourseCollection();
    }

    public void updatePayment(int enrollmentId, BigDecimal amount) throws Exception {
        dao.transferEnrollmentPayment(enrollmentId, amount);
    }

    public void close() throws Exception {
        dao.close();
    }
}