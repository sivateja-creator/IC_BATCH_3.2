import java.util.*;

public class MobileContactDirectory {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, String> contacts = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== MOBILE CONTACT DIRECTORY =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Mobile Number");
            System.out.println("3. Update Mobile Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display All Contacts");
            System.out.println("6. Check Contact Exists");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Contact Name: ");
                    String name = sc.nextLine().trim();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact Already Exists!");
                    } else {
                        System.out.print("Enter Mobile Number: ");
                        String mobile = sc.nextLine().trim();

                        if (name.isEmpty() || !mobile.matches("[0-9]{10}")) {
                            System.out.println("Invalid Name or Mobile Number!");
                        } else {
                            contacts.put(name, mobile);
                            System.out.println("Contact Added Successfully!");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Contact Name: ");
                    String searchName = sc.nextLine().trim();

                    if (contacts.containsKey(searchName)) {
                        System.out.println("Mobile Number: " + contacts.get(searchName));
                    } else {
                        System.out.println("Contact Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Contact Name: ");
                    String updateName = sc.nextLine().trim();

                    if (contacts.containsKey(updateName)) {
                        System.out.print("Enter New Mobile Number: ");
                        String newMobile = sc.nextLine().trim();

                        if (newMobile.matches("[0-9]{10}")) {
                            contacts.put(updateName, newMobile);
                            System.out.println("Mobile Number Updated Successfully!");
                        } else {
                            System.out.println("Invalid Mobile Number!");
                        }
                    } else {
                        System.out.println("Contact Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Contact Name to Delete: ");
                    String deleteName = sc.nextLine().trim();

                    if (contacts.containsKey(deleteName)) {
                        contacts.remove(deleteName);
                        System.out.println("Contact Deleted Successfully!");
                    } else {
                        System.out.println("Contact Not Found!");
                    }
                    break;

                case 5:
                    if (contacts.isEmpty()) {
                        System.out.println("No Contacts Available!");
                    } else {
                        System.out.println("\n===== ALL CONTACTS =====");

                        for (String contact : contacts.keySet()) {
                            System.out.println("Name: " + contact);
                            System.out.println("Mobile: " + contacts.get(contact));
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Contact Name: ");
                    String checkName = sc.nextLine().trim();

                    if (contacts.containsKey(checkName)) {
                        System.out.println("Contact Already Exists!");
                    } else {
                        System.out.println("Contact Does Not Exist!");
                    }
                    break;

                case 7:
                    System.out.println("Contact Directory Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}