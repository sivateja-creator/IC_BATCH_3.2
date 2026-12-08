import java.util.*;

public class D2T4Q21Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        boolean isAnagram = true;

        if (s1.length() != s2.length()) {
            isAnagram = false;
        } else {
            boolean[] visited = new boolean[s2.length()];

            for (int i = 0; i < s1.length(); i++) {
                boolean found = false;

                for (int j = 0; j < s2.length(); j++) {
                    if (s1.charAt(i) == s2.charAt(j) && !visited[j]) {
                        visited[j] = true;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    isAnagram = false;
                    break;
                }
            }
        }

        if (isAnagram) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}