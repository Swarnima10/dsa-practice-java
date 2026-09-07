//Floyd's Cycle Detection Algorithm
public class FindDuplicate {
	public static int duplicate(int[] nums) {
		int slow = 0;
		int fast = 0;
		do {
			slow = nums[slow];
			fast = nums[nums[fast]];
		} while (slow != fast);
		slow = 0;
		while (slow != fast) {
			slow = nums[slow];
			fast = nums[fast];
		}
		return slow;
	}
}

//TC:O(n)
//SC:O(1)
