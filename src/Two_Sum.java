import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Two_Sum {
	public static int[] twoSum(int[] nums, int target) {
		
		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			int complement = target - nums[i];
			if (map.containsKey(complement)) {
				return new int[] {map.get(complement),i};

			}
			map.put(nums[i], i);
		}
		return new int[]{};
	}
	
	public static void main(String[] args) {
		int[] nums = { 6, 9, 2, 1, 8 };
		int target = 9;
		int[] result = twoSum(nums, target);
		System.out.print(Arrays.toString(result));
		}
	}

	// Time Complexity: O(n)
	// Space Complexity: O(n)


