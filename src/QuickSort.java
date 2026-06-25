import java.util.Arrays;

public class QuickSort {
	public static void main(String[] args) {
		int[] arr = { 6, 3, 4, 1, 2, 9 };

		quickSort(arr, 0, arr.length - 1);
		System.out.println(Arrays.toString(arr));
	}

	private static void quickSort(int[] arr, int begin, int end) {
		if (begin < end) {
			int partition = findPartition(arr, begin, end);
			quickSort(arr, begin, partition - 1);
			quickSort(arr, partition + 1, end);
		}

	}

	private static int findPartition(int[] arr, int begin, int end) {
		int pivot = arr[end];
		int i = begin - 1;
		for (int j = begin; j < end; j++) {
			if (arr[j] < pivot) {
				i++;
				swap(arr, i, j);
			}
		}
		swap(arr, i + 1, end);
		return i + 1;
	}

	private static void swap(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
}
