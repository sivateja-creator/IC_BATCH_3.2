import java.util.*;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TrainingInstituteService service = new TrainingInstituteService();

        int choice = 0;

        try {

            do {

                System.out.println("\n===== TRAINING INSTITUTE MANAGEMENT =====");

                System.out.println("1. Insert Student");
                System.out.println("2. Insert Course");
                System.out.println("3. Enroll Student");
                System.out.println("4. Display All Students");
                System.out.println("5. Display All Courses");
                System.out.println("6. Search Student");
                System.out.println("7. Update Student");
                System.out.println("8. Delete Student");
                System.out.println("9. Display Enrolled Students");
                System.out.println("10. Display Pending Fees");
                System.out.println("11. Course-wise Collection");
                System.out.println("12. Update Enrollment Payment");
                System.out.println("13. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Department: ");
                        String department = sc.nextLine();

                        Student s = new Student(name, email, phone, department);

                        service.addStudent(s);

                        break;

                    case 2:

                        System.out.print("Course Name: ");
                        String courseName = sc.nextLine();

                        System.out.print("Course Fee: ");
                        BigDecimal fee = new BigDecimal(sc.nextLine());

                        System.out.print("Duration in Months: ");
                        int duration = sc.nextInt();

                        if (fee.compareTo(BigDecimal.ZERO) < 0 || duration <= 0) {
                            System.out.println("Invalid Course Details!");
                            break;
                        }

                        Course c = new Course(courseName, fee, duration);

                        service.addCourse(c);

                        break;

                    case 3:

                        System.out.print("Student ID: ");
                        int studentId = sc.nextInt();

                        System.out.print("Course ID: ");
                        int courseId = sc.nextInt();

                        System.out.print("Amount Paid: ");
                        BigDecimal amount = new BigDecimal(sc.next());

                        Enrollment e = new Enrollment(
                                studentId,
                                courseId,
                                amount,
                                "Pending");

                        service.enrollStudent(e);

                        break;

                    case 4:

                        service.displayStudents();

                        break;

                    case 5:

                        service.displayCourses();

                        break;

                    case 6:

                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();

                        service.searchStudent(id);

                        break;

                    case 7:

                        System.out.print("Student ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("New Name: ");
                        name = sc.nextLine();

                        System.out.print("New Email: ");
                        email = sc.nextLine();

                        System.out.print("New Phone: ");
                        phone = sc.nextLine();

                        System.out.print("New Department: ");
                        department = sc.nextLine();

                        Student updated = new Student(
                                id,
                                name,
                                email,
                                phone,
                                department);

                        service.updateStudent(updated);

                        break;

                    case 8:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        service.deleteStudent(id);

                        break;

                    case 9:

                        service.displayEnrollments();

                        break;

                    case 10:

                        service.displayPendingFees();

                        break;

                    case 11:

                        service.displayCourseCollection();

                        break;

                    case 12:

                        System.out.print("Enrollment ID: ");
                        int enrollmentId = sc.nextInt();

                        System.out.print("Additional Payment: ");
                        amount = new BigDecimal(sc.next());

                        service.updatePayment(enrollmentId, amount);

                        break;

                    case 13:

                        System.out.println("Training Institute System Closed!");

                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } while (choice != 13);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                service.close();
            } catch (Exception e) {
                System.out.println("Connection Closing Error: " + e.getMessage());
            }

            sc.close();
        }
    }
}