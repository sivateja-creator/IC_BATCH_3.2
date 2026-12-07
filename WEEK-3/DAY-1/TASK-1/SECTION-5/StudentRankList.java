import java.util.Scanner;

public class StudentRankList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            rank[i] = 1;

            for (int j = 0; j < n; j++) {

                if (marks[j] > marks[i]) {
                    rank[i]++;
                }
            }
        }

        System.out.println("\nStudent Rank List:");

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < n; j++) {

                if (rank[j] == i) {
                    System.out.println("Student " + (j + 1) +
                            " Marks: " + marks[j] +
                            " Rank: " + rank[j]);
                }
            }
        }

        System.out.println("\nTop 3 Students:");

        for (int i = 1; i <= 3 && i <= n; i++) {
            for (int j = 0; j < n; j++) {

                if (rank[j] == i) {
                    System.out.println("Student " + (j + 1) +
                            " - " + marks[j] + " Marks");
                }
            }
        }

        sc.close();
    }
}