import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        try {
            while (true) {
                System.out.println("\n--- Library Management System ---");
                System.out.println("1. Add Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book");
                System.out.println("4. Register Student Member");
                System.out.println("5. Register Faculty Member");
                System.out.println("6. Issue Book");
                System.out.println("7. Return Book");
                System.out.println("8. Display Available Books");
                System.out.println("9. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Available Copies: ");
                        int copies = sc.nextInt();

                        if (copies < 0) {
                            System.out.println("Invalid copies!");
                            break;
                        }

                        Book book = new Book(id, name, author, copies);
                        dao.addBook(book);
                        break;

                    case 2:
                        dao.displayBooks();
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();
                        dao.searchBook(id);
                        break;

                    case 4:
                    case 5:
                        System.out.print("Enter Member ID: ");
                        int memberId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Member Name: ");
                        String memberName = sc.nextLine();

                        LibraryMember member;

                        if (choice == 4) {
                            member = new StudentMember(memberId, memberName);
                            dao.registerMember(member, "Student");
                        } else {
                            member = new FacultyMember(memberId, memberName);
                            dao.registerMember(member, "Faculty");
                        }
                        break;

                    case 6:
                        System.out.print("Enter Book ID to Issue: ");
                        id = sc.nextInt();
                        dao.issueBook(id);
                        break;

                    case 7:
                        System.out.print("Enter Book ID to Return: ");
                        id = sc.nextInt();
                        dao.returnBook(id);
                        break;

                    case 8:
                        dao.displayAvailableBooks();
                        break;

                    case 9:
                        System.out.println("Library System Closed!");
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