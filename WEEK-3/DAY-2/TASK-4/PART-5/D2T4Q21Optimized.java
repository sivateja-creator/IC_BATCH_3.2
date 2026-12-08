import java.util.*;

public class D2T4Q21Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);

            if (!map.containsKey(ch) || map.get(ch) == 0) {
                System.out.println("Not Anagram");
                return;
            }

            map.put(ch, map.get(ch) - 1);
        }

        System.out.println("Anagram");
    }
}