
public class InversionCount {
	public static long mergeSort(int[] arr, int numberOfElements) {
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
		long leftInversion = mergeSort(leftArr, mid);
		long rightInversion = mergeSort(rightArr, numberOfElements - mid);
		long mergeInversion = merge(arr, leftArr, rightArr, mid, numberOfElements - mid);
		return leftInversion + rightInversion + mergeInversion;
	}

	private static long merge(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {
		int i = 0, j = 0, k = 0;
		long inversionCount = 0;
		while (i < left && j < right) {
			if (leftArr[i] <= rightArr[j]) {
				arr[k++] = leftArr[i++];
			} else {
				arr[k++] = rightArr[j++];
				inversionCount += (left - i);
			}
		}
		while (i < left) {
			arr[k++] = leftArr[i++];
		}
		while (j < right) {
			arr[k++] = rightArr[j++];
		}
		return inversionCount;
	}

	public static void main(String[] args) {

		int[] arr = { 38, 27, 43, 3, 9, 82, 10 };

		long inversions = mergeSort(arr, arr.length);
 
		System.out.println("Inversion Count: " + inversions);

		System.out.print("Sorted: ");
		for (int n : arr) {
			System.out.print(n + " ");
		}
	}
	// TC:O(nlogn)
	// SC:O(n)

}
