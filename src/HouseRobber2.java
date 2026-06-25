//houses are arranged in circular fashion
public class HouseRobber2 {
	public static int rob(int[] nums) {
		if (nums == null || nums.length == 0) {
	        return 0;
	    }

	    if (nums.length == 1) {
	        return nums[0];
	    }
		int[] skipLastHouse = new int[nums.length - 1];
		int[] skipFirstHouse = new int[nums.length - 1];

		for (int i = 0; i < nums.length - 1; i++) {
			skipLastHouse[i] = nums[i];
			skipFirstHouse[i] = nums[i + 1];
		}

		int lootSkippingFirst = robHelper(skipFirstHouse);
		int lootSkippingLast = robHelper(skipLastHouse);

		return Math.max(lootSkippingFirst, lootSkippingLast);

	}

	private static int robHelper(int[] nums) {
		if (nums == null || nums.length == 0) {
	        return 0;
	    }

	    if (nums.length == 1) {
	        return nums[0];
	    }
		int[] dp = new int[nums.length];
		dp[0] = nums[0];
		dp[1] = Math.max(nums[0], nums[1]);
		for (int i = 2; i < nums.length; i++) {
			dp[i] = Math.max(dp[i - 2] + nums[i], dp[i - 1]);
		}
		return dp[nums.length - 1];
	}

	public static void main(String[] args) {
		int[] nums = { 2, 7, 3, 1, 4, 2, 1 };
		int result = rob(nums);
		System.out.print(result);
	}
	
	//TC: O(n)
	//SC: O(n)

}
