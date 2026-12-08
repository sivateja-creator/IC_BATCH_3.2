import java.util.*;

public class OnlineExamination {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<Integer> students = new HashSet<>();

        int choice;

        do {
            System.out.println("\n===== ONLINE EXAMINATION REGISTRATION =====");
            System.out.println("1. Register Student");
            System.out.println("2. Check Student Registration");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Display Total Participants");
            System.out.println("5. Display Registered Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (students.add(id)) {
                        System.out.println("Student Registered Successfully!");
                    } else {
                        System.out.println("Student Already Registered!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    if (students.contains(searchId)) {
                        System.out.println("Student Is Registered!");
                    } else {
                        System.out.println("Student Is Not Registered!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Cancel: ");
                    int removeId = sc.nextInt();

                    if (students.remove(removeId)) {
                        System.out.println("Registration Cancelled Successfully!");
                    } else {
                        System.out.println("Student Registration Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Total Participants: " + students.size());
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No Students Registered!");
                    } else {
                        System.out.println("\nRegistered Student IDs:");

                        for (int student : students) {
                            System.out.println(student);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Examination Registration Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}