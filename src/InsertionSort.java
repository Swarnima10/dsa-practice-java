import java.util.Arrays;

public class InsertionSort {
	public static void main(String[] args) {
		int[] arr = { 4, 2, 7, 1, 8, 3 };
		sort(arr);
		System.out.println(Arrays.toString(arr));
	}

	private static void sort(int[] arr) {
		int n = arr.length;
		for (int i = 1; i < n; i++) {
			int key = arr[i];
			int j = i - 1;

			while (j >= 0 && arr[j] > key) {
				arr[j + 1] = arr[j];
				j = j - 1;
			}
			arr[j + 1] = key;
		}

	}
}

/*Case	Time Complexity
Best Case (already sorted)	O(n)
Average Case	O(n²)
Worst Case (reverse sorted)	O(n²)*/
