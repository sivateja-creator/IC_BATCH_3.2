public class Equibyo {
    public static void main(String[] args) {
        int a[] = { 1, 3, 5, 2, 2 };
        int totalsum = 0;
        for (int num:a) {
            totalsum+=num;
        }
        int leftsum=0;
            for (int i = 0; i <a.length; i++) {
                    int rightsum =totalsum-leftsum-a[i];
            if (leftsum == rightsum) {
                System.out.println(i);
                return;
            }
          leftsum+=a[i];
            }
            System.out.println("NO equilibrium index");
    }
}
