import java.util.ArrayList;

public class StudentOperations {
    private ArrayList<Student> students;
    private StudentDAO dao;

    public StudentOperations() throws Exception {
        dao = new StudentDAO();
        students = dao.getAllStudents();
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student student : students) {
            student.display();
        }
    }

    public void searchStudent(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                student.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public void displayByDepartment(String department) {
        boolean found = false;

        for (Student student : students) {
            if (student.getDepartment().equalsIgnoreCase(department)) {
                student.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found in this department!");
        }
    }

    public void addStudent(Student student) throws Exception {
        dao.insertStudent(student);
        students.add(student);
    }

    public void updateStudentMarks(int id, double marks) throws Exception {
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        for (Student student : students) {
            if (student.getStudentId() == id) {
                if (dao.updateMarks(id, marks)) {
                    student.setMarks(marks);
                    System.out.println("Marks updated successfully!");
                }
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public void removeStudent(int id) throws Exception {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                if (dao.deleteStudent(id)) {
                    students.remove(student);
                    System.out.println("Student deleted successfully!");
                }
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public void displayTotalStudents() {
        System.out.println("Total Students: " + students.size());
    }
}