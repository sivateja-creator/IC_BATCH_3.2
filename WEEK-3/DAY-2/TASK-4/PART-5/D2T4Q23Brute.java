import java.util.*;

public class D2T4Q23Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String vowels = "aeiouAEIOU";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < vowels.length(); j++) {
                if (s.charAt(i) == vowels.charAt(j)) {
                    count++;
                    break;
                }
            }
        }

        System.out.println("Vowel Count: " + count);
    }
}