import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[] arr = { 5, 6, 9, 2, 4, 3 };
		sort(arr);
		System.out.print(Arrays.toString(arr));
	}

	private static void sort(int[] arr) {
		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			boolean swapped = false;
			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
		}

	}
}

/*Case	Time Complexity

Best Case (already sorted)	O(n)
Average Case	O(n²)
Worst Case (reverse sorted)	O(n²)
Space Complexity O(1)*/
