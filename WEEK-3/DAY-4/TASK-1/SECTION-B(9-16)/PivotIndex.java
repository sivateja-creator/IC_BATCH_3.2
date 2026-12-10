public class PivotIndex {
    public static void main(String[] args) {
        int a[] = { 1, 7, 3, 6, 5, 6 };
        int n = a.length;
        int totalsum = 0;
        for (int num : a)
            totalsum += num;
        int leftsum = 0, rightsum = 0;
        for (int i = 0; i < n; i++) {
            rightsum = totalsum - leftsum - a[i];
            if (leftsum == rightsum) {
                System.out.print("pivot:" + i);
                return;
            }
            leftsum += a[i];
        }
        System.out.println("No pivot -1 !!");
    }
}
