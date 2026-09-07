import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayDivisibleByK {
	public static int longestSubArray(int[] nums, int k) {
		Map<Integer, Integer> remainderMap = new HashMap<>();
		remainderMap.put(0, -1);
		int prefixSum = 0;
		int res = 0;
		for (int i = 0; i < nums.length; i++) {
			prefixSum += nums[i];
			int remainder = prefixSum % k;
			if (remainder < 0) {
				remainder += k;
			}
			if (remainderMap.containsKey(remainder)) {
				res = Math.max(res, i - remainderMap.get(remainder));
			} else {
				remainderMap.put(remainder, i);
			}
		}
		return res;
	}
	
	 public static void main(String[] args) {

	        int[] nums = {2, 7, 6, 1, 4, 5};
	        int k = 3;

	        System.out.println(longestSubArray(nums, k));
	    }

}

/*Time Complexity
O(n)
Space Complexity
O(min(n, k)) (there are at most k distinct remainders, though the map implementation may grow up to O(n) in general).*/
