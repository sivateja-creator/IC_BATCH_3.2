import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            StudentOperations operations = new StudentOperations();

            while (true) {
                System.out.println("\n--- Student Management Using ArrayList ---");
                System.out.println("1. Display All Students");
                System.out.println("2. Search Student");
                System.out.println("3. Display Students By Department");
                System.out.println("4. Add Student");
                System.out.println("5. Update Student Marks");
                System.out.println("6. Delete Student");
                System.out.println("7. Display Total Students");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        operations.displayAllStudents();
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        operations.searchStudent(id);
                        break;

                    case 3:
                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();
                        operations.displayByDepartment(department);
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        department = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        if (age <= 0 || marks < 0 || marks > 100) {
                            System.out.println("Invalid student details!");
                            break;
                        }

                        Student student = new Student(id, name, department, age, marks);
                        operations.addStudent(student);
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        marks = sc.nextDouble();

                        operations.updateStudentMarks(id, marks);
                        break;

                    case 6:
                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();
                        operations.removeStudent(id);
                        break;

                    case 7:
                        operations.displayTotalStudents();
                        break;

                    case 8:
                        System.out.println("Student Management System Closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}