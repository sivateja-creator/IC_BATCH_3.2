public class Equi {
    public static void main(String[] args) {
        int a[] = { 1, 1, 1, 1, 5, 2, 2 };
        int l = a.length;
        int pivot = -1;
        for (int k = 1; k < l; k++) {
            int ls = 0;
            int rs = 0;
            pivot = k;
            for (int i = 0; i < l; i++) {
                if (i < pivot) {
                    ls += a[i];
                } else if (i > pivot) {
                    rs += a[i];
                }
            }
            if (ls == rs) {
                System.out.println("Index:" + pivot);
                break;
            }

        }

    }
}
