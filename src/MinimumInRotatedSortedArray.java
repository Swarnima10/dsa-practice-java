
public class MinimumInRotatedSortedArray {
	private static int minimumInRotatedSortedArray(int[] nums) {
		int left = 0;
		int right = nums.length - 1;
		while (left < right) {
			int mid = left + (right - left) / 2;
			//Minimum lies right side.
			if (nums[mid] > nums[right]) {
				left = mid + 1;
			} else {
				right = mid;
			}
		}
		return nums[left];

	}

	public static void main(String[] args) {
		int[] nums = { 5, 7, 8, 12, 15, 20, -7, -4, 0, 2 };
		int result = minimumInRotatedSortedArray(nums);
		System.out.print(result);
	}
	
	//TC:O(logn)

}
