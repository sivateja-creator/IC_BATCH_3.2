import java.util.LinkedHashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            StudentDAO dao = new StudentDAO();
            LinkedHashSet<String> students = dao.getAllStudentNames();

            while (true) {
                System.out.println("\n--- Student Name Management ---");
                System.out.println("1. Display All Student Names");
                System.out.println("2. Search Student Name");
                System.out.println("3. Add Student Name");
                System.out.println("4. Remove Student Name");
                System.out.println("5. Display Total Unique Names");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        if (students.isEmpty()) {
                            System.out.println("No students found!");
                        } else {
                            System.out.println("Student Names:");
                            for (String name : students) {
                                System.out.println(name);
                            }
                        }
                        break;

                    case 2:
                        System.out.print("Enter Student Name: ");
                        String searchName = sc.nextLine();

                        if (students.contains(searchName)) {
                            System.out.println("Student found!");
                        } else {
                            System.out.println("Student not found!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        if (students.contains(name)) {
                            System.out.println("Duplicate name! Name already exists.");
                        } else {
                            dao.insertStudent(id, name, department);
                            students.add(name);
                        }
                        break;

                    case 4:
                        System.out.print("Enter Student Name to Remove: ");
                        String removeName = sc.nextLine();

                        if (students.remove(removeName)) {
                            System.out.println("Student name removed successfully!");
                        } else {
                            System.out.println("Student name not found!");
                        }
                        break;

                    case 5:
                        System.out.println("Total Unique Student Names: " + students.size());
                        break;

                    case 6:
                        System.out.println("Student Management Closed!");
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