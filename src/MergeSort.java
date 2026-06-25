
public class MergeSort {
	public static void mergeSort(int[] arr, int numberOfElements) {
		if (numberOfElements < 2) {
			return;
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
		mergeSort(leftArr, mid);
		mergeSort(rightArr, numberOfElements - mid);
		merge(arr, leftArr, rightArr, mid, numberOfElements - mid);
	}

	private static void merge(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {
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
        MergeSort sol = new MergeSort();
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        sol.mergeSort(arr, 7);
 
        System.out.print("Sorted: ");
        for (int n : arr) System.out.print(n + " ");
        // Output: 3 9 10 27 38 43 82
    }
	//TC:O(nlogn)
	//SC:O(n)

}
