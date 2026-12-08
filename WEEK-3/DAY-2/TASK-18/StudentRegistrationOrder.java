import java.util.*;

public class StudentRegistrationOrder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT REGISTRATION MANAGEMENT =====");
            System.out.println("1. Add Student Registration");
            System.out.println("2. Remove Registration");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (students.containsKey(id)) {
                        System.out.println("Student Already Registered!");
                    } else {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine().trim();

                        if (name.isEmpty()) {
                            System.out.println("Invalid Student Name!");
                        } else {
                            students.put(id, name);
                            System.out.println("Student Registered Successfully!");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to Remove: ");
                    int removeId = sc.nextInt();

                    if (students.containsKey(removeId)) {
                        students.remove(removeId);
                        System.out.println("Registration Cancelled Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    if (students.containsKey(searchId)) {
                        System.out.println("Student ID: " + searchId);
                        System.out.println("Student Name: " + students.get(searchId));
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Students Registered!");
                    } else {
                        System.out.println("\n===== STUDENT REGISTRATION ORDER =====");

                        for (Map.Entry<Integer, String> entry : students.entrySet()) {
                            System.out.println("Student ID: " + entry.getKey());
                            System.out.println("Student Name: " + entry.getValue());
                            System.out.println("--------------------");
                        }

                        System.out.println("Total Students: " + students.size());
                    }
                    break;

                case 5:
                    System.out.println("Registration Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}