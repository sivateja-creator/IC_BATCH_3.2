import java.util.Scanner;

public class MatrixDiagonalAnalysis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {

            primarySum += arr[i][i];

            secondarySum += arr[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal Sum: " + primarySum);
        System.out.println("Secondary Diagonal Sum: " + secondarySum);

        if (primarySum > secondarySum) {
            System.out.println("Primary Diagonal Sum is Greater");
        } else if (secondarySum > primarySum) {
            System.out.println("Secondary Diagonal Sum is Greater");
        } else {
            System.out.println("Both Diagonal Sums are Equal");
        }

        sc.close();
    }
}