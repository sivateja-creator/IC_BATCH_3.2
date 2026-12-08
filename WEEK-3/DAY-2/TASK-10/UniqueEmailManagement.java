import java.util.*;

public class UniqueEmailManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<String> emails = new HashSet<>();

        int choice;

        do {
            System.out.println("\n===== UNIQUE EMAIL MANAGEMENT =====");
            System.out.println("1. Add Email");
            System.out.println("2. Search Email");
            System.out.println("3. Remove Email");
            System.out.println("4. Display All Emails");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Email Address: ");
                    String email = sc.nextLine().trim();

                    if (emails.add(email)) {
                        System.out.println("Email Added Successfully!");
                    } else {
                        System.out.println("Duplicate Email! Already Exists.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Email to Search: ");
                    String searchEmail = sc.nextLine().trim();

                    if (emails.contains(searchEmail)) {
                        System.out.println("Email Found!");
                    } else {
                        System.out.println("Email Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Email to Remove: ");
                    String removeEmail = sc.nextLine().trim();

                    if (emails.remove(removeEmail)) {
                        System.out.println("Email Removed Successfully!");
                    } else {
                        System.out.println("Email Not Found!");
                    }
                    break;

                case 4:
                    if (emails.isEmpty()) {
                        System.out.println("No Emails Available!");
                    } else {
                        System.out.println("\n===== ALL UNIQUE EMAILS =====");

                        for (String e : emails) {
                            System.out.println(e);
                        }

                        System.out.println("Total Emails: " + emails.size());
                    }
                    break;

                case 5:
                    System.out.println("Email Management Application Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}