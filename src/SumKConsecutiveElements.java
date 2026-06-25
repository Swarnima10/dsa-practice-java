
public class SumKConsecutiveElements {
	public static int maxsumKConsecutiveElements(int[] nums, int k) {

		int wsum = 0;
		int msum = Integer.MIN_VALUE;

		for (int i = 0; i < k; i++) {
			wsum += nums[i];
		}

		msum = wsum;

		for (int i = k; i < nums.length; i++) {
			wsum = wsum - nums[i - k] + nums[i];
			msum = Math.max(msum, wsum);
		}
		return msum;

	}

	public static void main(String[] args) {
		int[] nums = { 4, 3, 2, 17, 9 };
		int result = maxsumKConsecutiveElements(nums, 3);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(1)
}
