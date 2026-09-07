
public class AllocateBooks {
	static int findPages(int[] arr, int n, int m) {
		// More students than books -> impossible
		if (m > n) {
			return -1;
		}
		int low = 0;
		int high = 0;
		for (int page : arr) {
			low = Math.max(low, page);
			high += page;
		}
		while (low <= high) {
			int mid = low + (high - low) / 2;
			int countStudents = count(arr, mid);
			if (countStudents > m) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		return low;
	}

	private static int count(int[] arr, int pages) {
		int pagesCount = 0;
		int students = 1;
		for (int page : arr) {
			if (pagesCount + page <= pages) {
				pagesCount += page;
			} else {
				students++;
				pagesCount = page;
			}
		}
		return students;

	}

}

//TC: O(N * log(sum of pages))
//SC: O(1)
