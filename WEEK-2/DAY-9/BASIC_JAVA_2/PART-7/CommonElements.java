import java.util.Scanner;

public class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int n2 = sc.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        boolean found = false;

        System.out.println("Common elements:");

        for (int i = 0; i < n1; i++) {
            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (arr1[i] == arr1[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = 0; j < n2; j++) {
                    if (arr1[i] == arr2[j]) {
                        System.out.println(arr1[i]);
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No common elements found.");
        }
    }
}