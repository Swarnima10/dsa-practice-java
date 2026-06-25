import java.util.Arrays;

//Selection sort repeatedly selects the smallest element
//from the unsorted portion and places it at its correct position.
//It is useful when memory is limited and minimizing swaps is important.
public class SelectionSort {
	public static void main(String[] args) {
		int[] arr = { 4, 6, 3, 2, 7 };
		sort(arr);
		System.out.println(Arrays.toString(arr));
	}

	private static void sort(int[] arr) {
		int n = arr.length;

		for (int i = 0; i < n - 1; i++) {
			int min_index = i;
			for (int j = i + 1; j < n ; j++) {
				if (arr[j] < arr[min_index]) {
					min_index = j;
				}
			}
			int temp = arr[min_index];
			arr[min_index] = arr[i];
			arr[i] = temp;
		}
	}
}

// TC:O(n^2)
// SC:O(1)
