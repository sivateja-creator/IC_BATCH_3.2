import java.util.*;

public class BrowserBackButton {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack<String> history = new Stack<>();

        int choice;

        do {
            System.out.println("\n===== BROWSER NAVIGATION SYSTEM =====");
            System.out.println("1. Visit New URL");
            System.out.println("2. Back");
            System.out.println("3. Display Current Page");
            System.out.println("4. Display Navigation History");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter URL: ");
                    String url = sc.nextLine().trim();

                    if (url.isEmpty()) {
                        System.out.println("Invalid URL!");
                    } else {
                        history.push(url);
                        System.out.println("Page Visited Successfully!");
                    }
                    break;

                case 2:
                    if (history.size() <= 1) {
                        System.out.println("No Previous Page Available!");
                    } else {
                        String currentPage = history.pop();
                        System.out.println("Going Back From: " + currentPage);
                        System.out.println("Previous Page: " + history.peek());
                    }
                    break;

                case 3:
                    if (history.isEmpty()) {
                        System.out.println("No Page Visited Yet!");
                    } else {
                        System.out.println("Current Page: " + history.peek());
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("No Navigation History Available!");
                    } else {
                        System.out.println("\n===== NAVIGATION HISTORY =====");

                        for (int i = history.size() - 1; i >= 0; i--) {
                            System.out.println(history.get(i));
                        }
                    }
                    break;

                case 5:
                    System.out.println("Browser Navigation System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}