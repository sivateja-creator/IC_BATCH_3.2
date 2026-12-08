import java.util.*;

public class Task4WarehouseStockRearrangement {

    public static void main(String[] args) {

        int[] arr = { 0, 25, 0, 40, 15, 0, 30 };

        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        System.out.println("Rearranged Array:");

        System.out.println(Arrays.toString(arr));
    }
}