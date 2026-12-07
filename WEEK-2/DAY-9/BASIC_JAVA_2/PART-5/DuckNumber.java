import java.util.Scanner;

public class DuckNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String n = sc.next();

        boolean found = false;

        if (n.charAt(0) != '0') {
            for (int i = 1; i < n.length(); i++) {
                if (n.charAt(i) == '0') {
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            System.out.println("Duck Number");
        } else {
            System.out.println("Not a Duck Number");
        }

        sc.close();
    }
}