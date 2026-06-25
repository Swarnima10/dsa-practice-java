
public class SearchInRotatedSortedArray {

	public static void main(String[] args) {
		int[] arr = { 4, 5, 6, 7, 1, 2, 3 };
		int target = 2;
		int result = search(arr, target);
		System.out.print(result);
	}

	private static int search(int[] nums, int target) {
		int low = 0;
		int high = nums.length - 1;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			if (nums[mid] == target) {
				return mid;
			}

			// first half is sorted
			if (nums[low] <= nums[mid]) {
				if (nums[low] <= target && target < nums[mid]) {
					high = mid - 1;
				} else {
					low = mid + 1;
				}

			} else {
				if (nums[mid] < target && target <= nums[high]) {
					low = mid + 1;

				} else {
					high = mid - 1;
				}
			}
			

		}
		return -1;
	}

}

//Time : O(log n)
//Space: O(1)
