package mergeSort;

public class MergeSort {
    static int[] mergeSort(int[] arr) {
        if (arr.length <= 1) {
            return arr;
        }
        if (arr.length % 2 == 0) {
            int index = arr.length / 2;
            int[] leftArr = new int[index];
            int[] rightArr = new int[index];
            System.arraycopy(arr, 0, leftArr, 0, index);
            System.arraycopy(arr, index, rightArr, 0, index);


            return mergeArrays(mergeSort(leftArr), mergeSort(rightArr));
        } else {
            int index = arr.length / 2;
            int[] leftArr = new int[index];
            int[] rightArr = new int[index + 1];
            System.arraycopy(arr, 0, leftArr, 0, index);
            System.arraycopy(arr, index, rightArr, 0, index + 1);

            return mergeArrays(mergeSort(leftArr), mergeSort(rightArr));
        }


    }

    static int[] mergeArrays(int[] leftArr, int[] rightArr) {
        int[] result = new int[leftArr.length + rightArr.length];

        int leftIndex = 0;
        int rightIndex = 0;
        int resultIndex = 0;

        while (leftIndex < leftArr.length && rightIndex < rightArr.length) {
            if (leftArr[leftIndex] <= rightArr[rightIndex]) {
                result[resultIndex] = leftArr[leftIndex];
                leftIndex++;
            } else {
                result[resultIndex] = rightArr[rightIndex];
                rightIndex++;
            }
            resultIndex++;
        }

        while (leftIndex < leftArr.length) {
            result[resultIndex] = leftArr[leftIndex];
            leftIndex++;
            resultIndex++;
        }

        while (rightIndex < rightArr.length) {
            result[resultIndex] = rightArr[rightIndex];
            rightIndex++;
            resultIndex++;
        }

        return result;
    }

}
