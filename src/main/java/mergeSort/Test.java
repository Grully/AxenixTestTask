package mergeSort;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {

        int[] arr = new int[] {2, 8, 17, 28, 3, 46, 14, 3, 18, 34, 40};
        System.out.println(Arrays.toString(MergeSort.mergeSort(arr)));

    }
}
