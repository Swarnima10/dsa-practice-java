public class ReversePairs {

    public static int mergeSort(int[] arr, int numberOfElements) {

        if (numberOfElements < 2) {
            return 0;
        }

        int mid = numberOfElements / 2;

        int[] leftArr = new int[mid];
        int[] rightArr = new int[numberOfElements - mid];

        for (int i = 0; i < mid; i++) {
            leftArr[i] = arr[i];
        }

        for (int i = mid; i < numberOfElements; i++) {
            rightArr[i - mid] = arr[i];
        }

        int count = 0;

        // Count inside left half
        count += mergeSort(leftArr, mid);

        // Count inside right half
        count += mergeSort(rightArr, numberOfElements - mid);

        // Count between left and right halves
        count += count(leftArr, rightArr);

        // Merge back
        merge(arr, leftArr, rightArr, mid, numberOfElements - mid);

        return count;
    }

    private static int count(int[] leftArr, int[] rightArr) {

        int right = 0;
        int count = 0;

        for (int i = 0; i < leftArr.length; i++) {

            while (right < rightArr.length &&
                    leftArr[i] > 2L * rightArr[right]) {
                right++;
            }

            count += right;
        }

        return count;
    }

    private static void merge(int[] arr, int[] leftArr, int[] rightArr,
                              int left, int right) {

        int i = 0, j = 0, k = 0;

        while (i < left && j < right) {

            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < left) {
            arr[k++] = leftArr[i++];
        }

        while (j < right) {
            arr[k++] = rightArr[j++];
        }
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 3, 1};

        System.out.println(mergeSort(arr, arr.length)); // 2
    }
}