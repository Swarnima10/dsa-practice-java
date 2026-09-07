import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations2 {
	public static List<List<Integer>> permutationDuplicates(int[] nums) {
		List<List<Integer>> result = new ArrayList<>();
		Arrays.sort(nums);
		backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);
		return result;
	}

	private static void backtrack(List<List<Integer>> result, ArrayList tempList, int[] nums, boolean[] used) {
		//if we match the length it is a permutation
		if (tempList.size() == nums.length) {
			result.add(new ArrayList<>(tempList));
			return;
		}

		for (int i = 0; i < nums.length; i++) {
			//skip if we get same element
			if (used[i])
				continue;
			
			 // Skip duplicates
	        if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])
	            continue;
	        
			//add the new element and mark it as used
			used[i] = true;
			tempList.add(nums[i]);
			
			//go back to try other element
			backtrack(result, tempList, nums, used);
			
			//remove the elemnt and mark it as unused
			tempList.remove(tempList.size() - 1);
			used[i] = false;
		}

	}

}

//TC: O(nxn!)
//SC:O(nxn!)
