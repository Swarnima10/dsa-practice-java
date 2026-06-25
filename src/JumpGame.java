
public class JumpGame {
	public static boolean jumpGame(int[] nums) {
		int finalposition = nums.length - 1;
		for (int i = nums.length - 2; i >= 0; i--) {
			if (i + nums[i] >= finalposition) {
				finalposition = i;
			}
		}
		return finalposition == 0;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 1, 2, 3, 2, 1, 0, 0, 1, 3 };
		boolean result = jumpGame(nums);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(1)
}
