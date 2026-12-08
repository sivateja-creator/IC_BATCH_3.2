import java.util.*;

public class UndoOperationManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack<String> operations = new Stack<>();

        int choice;

        do {
            System.out.println("\n===== TEXT EDITOR UNDO MANAGEMENT =====");
            System.out.println("1. Add New Operation");
            System.out.println("2. Undo Last Operation");
            System.out.println("3. Display Operation History");
            System.out.println("4. Display Last Operation");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Operation: ");
                    String operation = sc.nextLine().trim();

                    if (operation.isEmpty()) {
                        System.out.println("Operation Cannot Be Empty!");
                    } else {
                        operations.push(operation);
                        System.out.println("Operation Added Successfully!");
                    }
                    break;

                case 2:
                    if (operations.isEmpty()) {
                        System.out.println("No Operations Available to Undo!");
                    } else {
                        String undone = operations.pop();
                        System.out.println("Undo Operation: " + undone);
                    }
                    break;

                case 3:
                    if (operations.isEmpty()) {
                        System.out.println("No Operation History Available!");
                    } else {
                        System.out.println("\n===== OPERATION HISTORY =====");

                        for (int i = operations.size() - 1; i >= 0; i--) {
                            System.out.println(operations.get(i));
                        }
                    }
                    break;

                case 4:
                    if (operations.isEmpty()) {
                        System.out.println("No Last Operation Available!");
                    } else {
                        System.out.println("Last Performed Operation: " + operations.peek());
                    }
                    break;

                case 5:
                    System.out.println("Undo Management System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}