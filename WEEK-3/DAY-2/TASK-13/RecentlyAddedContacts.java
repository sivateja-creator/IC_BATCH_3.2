import java.util.*;

public class RecentlyAddedContacts {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedHashSet<String> contacts = new LinkedHashSet<>();

        int choice;

        do {
            System.out.println("\n===== CONTACT MANAGEMENT =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Remove Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Contact Name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Contact Name Cannot Be Empty!");
                    } else if (contacts.add(name)) {
                        System.out.println("Contact Added Successfully!");
                    } else {
                        System.out.println("Contact Already Exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Contact Name to Search: ");
                    String search = sc.nextLine().trim();

                    if (contacts.contains(search)) {
                        System.out.println("Contact Found!");
                    } else {
                        System.out.println("Contact Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Contact Name to Remove: ");
                    String remove = sc.nextLine().trim();

                    if (contacts.remove(remove)) {
                        System.out.println("Contact Removed Successfully!");
                    } else {
                        System.out.println("Contact Not Found!");
                    }
                    break;

                case 4:
                    if (contacts.isEmpty()) {
                        System.out.println("No Contacts Available!");
                    } else {
                        System.out.println("\n===== SAVED CONTACTS =====");

                        for (String contact : contacts) {
                            System.out.println(contact);
                        }

                        System.out.println("Total Contacts: " + contacts.size());
                    }
                    break;

                case 5:
                    System.out.println("Contact Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}