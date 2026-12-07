import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            Student student = new Student(id, name, age, department, email);

            dao.insertStudent(student);

            System.out.println("\n--- All Student Details ---");

            List<Student> students = dao.displayAllStudents();

            for (Student s : students) {
                System.out.println("Student ID: " + s.getStudentId());
                System.out.println("Name: " + s.getStudentName());
                System.out.println("Age: " + s.getAge());
                System.out.println("Department: " + s.getDepartment());
                System.out.println("Email: " + s.getEmail());
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}