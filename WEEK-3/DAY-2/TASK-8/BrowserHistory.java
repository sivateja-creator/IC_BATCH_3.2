import java.util.*;

public class BrowserHistory {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> history = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== BROWSER HISTORY MANAGEMENT =====");
            System.out.println("1. Visit Website");
            System.out.println("2. Display History");
            System.out.println("3. Remove Website");
            System.out.println("4. Recently Visited Website");
            System.out.println("5. Clear History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Website URL: ");
                    String url = sc.nextLine();

                    history.add(url);

                    System.out.println("Website Visited Successfully!");
                    break;

                case 2:
                    if (history.isEmpty()) {
                        System.out.println("Browsing History Is Empty!");
                    } else {
                        System.out.println("\n===== BROWSING HISTORY =====");

                        for (String website : history) {
                            System.out.println(website);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter URL to Remove: ");
                    String removeUrl = sc.nextLine();

                    if (history.remove(removeUrl)) {
                        System.out.println("Website Removed Successfully!");
                    } else {
                        System.out.println("Website Not Found!");
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("No Recently Visited Website!");
                    } else {
                        System.out.println(
                                "Recently Visited Website: " + history.getLast());
                    }
                    break;

                case 5:
                    history.clear();
                    System.out.println("Complete Browsing History Cleared!");
                    break;

                case 6:
                    System.out.println("Browser History Application Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}