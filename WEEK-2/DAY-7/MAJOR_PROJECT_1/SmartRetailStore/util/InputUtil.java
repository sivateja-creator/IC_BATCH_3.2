package util;

import java.util.Scanner;

/** Safe console input helpers (handles invalid numbers and empty text). */
public class InputUtil {

    private static final Scanner SC = new Scanner(System.in);

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(SC.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(SC.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    public static String readNonEmpty(String prompt) {
        while (true) {
            String s = readString(prompt);
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    public static int readPositiveInt(String prompt) {
        while (true) {
            int n = readInt(prompt);
            if (n > 0) {
                return n;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    public static int readNonNegativeInt(String prompt) {
        while (true) {
            int n = readInt(prompt);
            if (n >= 0) {
                return n;
            }
            System.out.println("Value cannot be negative.");
        }
    }

    public static double readPositiveDouble(String prompt) {
        while (true) {
            double d = readDouble(prompt);
            if (d > 0) {
                return d;
            }
            System.out.println("Value must be greater than zero.");
        }
    }
}
