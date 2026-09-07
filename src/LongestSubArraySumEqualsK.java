import java.util.HashMap;
import java.util.Map;

public class LongestSubArraySumEqualsK {
	public static int longestSubArray(int[] nums, int k) {
		Map<Integer, Integer> sumSeenMap = new HashMap<>();
		sumSeenMap.put(0, -1);
		int prefixSum = 0;
		int res = 0;
		for (int i = 0; i < nums.length; i++) {
			prefixSum += nums[i];
			if (sumSeenMap.containsKey(prefixSum - k)) {
				res = Math.max(res, i - sumSeenMap.get(prefixSum - k));
			}
			if (!sumSeenMap.containsKey(prefixSum)) {
				sumSeenMap.put(prefixSum, i);
			}
		}
		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 10, 5, 2, 7, 1, -10 };
		int k = 15;
		int result = longestSubArray(nums, k);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(n)

}
