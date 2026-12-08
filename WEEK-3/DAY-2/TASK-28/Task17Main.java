import java.util.*;

public class Task17Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        ArrayList<Student> students = new ArrayList<>();

        int choice;

        try {

            students = dao.getAllStudents();

            do {

                System.out.println("\n===== STUDENT MANAGEMENT =====");
                System.out.println("1. Display All Students");
                System.out.println("2. Search by Department");
                System.out.println("3. Highest Marks Student");
                System.out.println("4. Insert Student");
                System.out.println("5. Refresh ArrayList");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        for (Student s : students) {
                            s.display();
                        }

                        if (students.isEmpty()) {
                            System.out.println("No Students Found!");
                        }

                        break;

                    case 2:

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        boolean found = false;

                        for (Student s : students) {

                            if (s.getDepartment().equalsIgnoreCase(department)) {
                                s.display();
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("No Students Found!");
                        }

                        break;

                    case 3:

                        if (students.isEmpty()) {
                            System.out.println("No Students Found!");
                            break;
                        }

                        Student highest = students.get(0);

                        for (Student s : students) {

                            if (s.getMarks() > highest.getMarks()) {
                                highest = s;
                            }
                        }

                        System.out.println("Highest Marks Student:");
                        highest.display();

                        break;

                    case 4:

                        System.out.print("Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Department: ");
                        department = sc.nextLine();

                        System.out.print("Marks: ");
                        double marks = sc.nextDouble();

                        if (marks < 0 || marks > 100) {
                            System.out.println("Invalid Marks!");
                            break;
                        }

                        Student s = new Student(name, email, department, marks);

                        dao.insertStudent(s);

                        students = dao.getAllStudents();

                        System.out.println("ArrayList Refreshed!");

                        break;

                    case 5:

                        students = dao.getAllStudents();

                        System.out.println("ArrayList Refreshed Successfully!");

                        break;

                    case 6:
                        System.out.println("Student System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {

            try {
                dao.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            sc.close();
        }
    }
}