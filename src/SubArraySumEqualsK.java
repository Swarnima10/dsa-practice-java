import java.util.HashMap;
import java.util.Map;

public class SubArraySumEqualsK {
	public static int subArraySum(int[] nums, int k) {
		Map<Integer, Integer> sumcountMap = new HashMap<>();
		sumcountMap.put(0, 1);

		int result = 0;
		int prefixSum = 0;
		for (int num : nums) {
			prefixSum = prefixSum + num;
			if (sumcountMap.containsKey(prefixSum - k)) {
				result += sumcountMap.get(prefixSum - k);
			}
			sumcountMap.put(prefixSum, sumcountMap.getOrDefault(prefixSum, 0) + 1);
		}
		return result;

	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4 };
		int k = 3;
		System.out.print(subArraySum(nums, k));
	}
	
	//TC:O(n)
	//SC:O(n)

}
