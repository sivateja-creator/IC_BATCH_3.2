import dao.StudentDAO;
import java.util.*;
import model.Student;
import model.StudentMarks;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<StudentMarks> marksList = new ArrayList<>();

    static HashSet<String> departments = new HashSet<>();
    static HashMap<Integer, String> studentMap = new HashMap<>();
    static TreeSet<Integer> uniqueMarks = new TreeSet<>();

    static StudentDAO dao = new StudentDAO();

    public static void refreshCollections() throws Exception {
        students = dao.getAllStudents();
        marksList = dao.getAllMarks();

        departments.clear();
        studentMap.clear();
        uniqueMarks.clear();

        for (Student s : students) {
            departments.add(s.getDepartment());
            studentMap.put(s.getStudentId(), s.getStudentName());
        }

        for (StudentMarks m : marksList) {
            uniqueMarks.add(m.getMarks());
        }
    }

    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    public static void searchStudent(int id) {
        if (studentMap.containsKey(id)) {
            System.out.println("Student ID: " + id);
            System.out.println("Student Name: " + studentMap.get(id));
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void displayDepartments() {
        System.out.println("Unique Departments:");

        for (String department : departments) {
            System.out.println(department);
        }
    }

    public static void displayUniqueMarks() {
        System.out.println("Unique Marks in Ascending Order:");

        for (int mark : uniqueMarks) {
            System.out.println(mark);
        }
    }

    public static void calculateAverage() {
        if (marksList.isEmpty()) {
            System.out.println("No marks available!");
            return;
        }

        double total = 0;

        for (StudentMarks m : marksList) {
            total += m.getMarks();
        }

        double average = total / marksList.size();

        System.out.println("Average Marks: " + average);
    }

    public static void displayAbove80() {
        boolean found = false;

        System.out.println("Students Scoring Above 80:");

        for (StudentMarks m : marksList) {
            if (m.getMarks() > 80) {
                for (Student s : students) {
                    if (s.getStudentId() == m.getStudentId()) {
                        System.out.println("Student Name: " + s.getStudentName());
                        System.out.println("Subject: " + m.getSubject());
                        System.out.println("Marks: " + m.getMarks());
                        System.out.println("---------------------------");
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No students scored above 80!");
        }
    }

    public static void addStudent(Scanner sc) throws Exception {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        if (age <= 0) {
            System.out.println("Invalid age!");
            return;
        }

        Student student = new Student(id, name, department, age);

        dao.insertStudent(student);
        refreshCollections();
    }

    public static void addMarks(Scanner sc) throws Exception {
        System.out.print("Enter Mark ID: ");
        int markId = sc.nextInt();

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        if (!studentMap.containsKey(studentId)) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        StudentMarks studentMarks =
            new StudentMarks(markId, studentId, subject, marks);

        dao.insertMarks(studentMarks);
        refreshCollections();
    }

    public static void updateMarks(Scanner sc) throws Exception {
        System.out.print("Enter Mark ID: ");
        int markId = sc.nextInt();

        System.out.print("Enter New Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        if (dao.updateMarks(markId, marks)) {
            System.out.println("Marks updated successfully!");
            refreshCollections();
        } else {
            System.out.println("Mark record not found!");
        }
    }

    public static void deleteStudent(Scanner sc) throws Exception {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (dao.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
            refreshCollections();
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void generateReport() {
        System.out.println("\n========== STUDENT ACADEMIC REPORT ==========");

        for (Student s : students) {
            s.display();

            System.out.println("Academic Records:");

            boolean found = false;
            double total = 0;
            int count = 0;

            for (StudentMarks m : marksList) {
                if (m.getStudentId() == s.getStudentId()) {
                    m.display();
                    total += m.getMarks();
                    count++;
                    found = true;
                }
            }

            if (found) {
                System.out.println("Total Marks: " + total);
                System.out.println("Average Marks: " + (total / count));
            } else {
                System.out.println("No marks available!");
            }

            System.out.println("=============================================");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            refreshCollections();

            while (true) {
                System.out.println("\n===== STUDENT ACADEMIC MANAGEMENT =====");
                System.out.println("1. Display All Students");
                System.out.println("2. Search Student");
                System.out.println("3. Display Unique Departments");
                System.out.println("4. Display Unique Marks");
                System.out.println("5. Calculate Average Marks");
                System.out.println("6. Display Students Above 80");
                System.out.println("7. Add Student");
                System.out.println("8. Add Student Marks");
                System.out.println("9. Update Student Marks");
                System.out.println("10. Delete Student");
                System.out.println("11. Generate Academic Report");
                System.out.println("12. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        displayStudents();
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        searchStudent(id);
                        break;

                    case 3:
                        displayDepartments();
                        break;

                    case 4:
                        displayUniqueMarks();
                        break;

                    case 5:
                        calculateAverage();
                        break;

                    case 6:
                        displayAbove80();
                        break;

                    case 7:
                        addStudent(sc);
                        break;

                    case 8:
                        addMarks(sc);
                        break;

                    case 9:
                        updateMarks(sc);
                        break;

                    case 10:
                        deleteStudent(sc);
                        break;

                    case 11:
                        generateReport();
                        break;

                    case 12:
                        System.out.println("Application Closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}