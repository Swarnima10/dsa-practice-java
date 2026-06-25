import java.util.ArrayList;
import java.util.List;

public class Print_List_Subsets_Sum_Backtrack {
	
	public static void backtrackSubsets(int[] arr, int sum, int start, List<Integer> temp, List<List<Integer>> result) {
		if(sum == 0) {
			result.add(new ArrayList<>(temp));
			return;
		}
		if(sum<0) {
			return;
		}
		for(int i= start; i<arr.length; i++) {
			temp.add(arr[i]);
			backtrackSubsets(arr, sum - arr[i], i+1, temp, result);
			temp.remove(temp.size()-1);
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {6,9,2,1,8};
		int target = 9;
		List<List<Integer>> result = new ArrayList<>();
		backtrackSubsets(arr, target, 0, new ArrayList<>(), result);
		
		System.out.println(result);
	}
	// TC: O(n*2^n)
	// SC: O(2n) = o(n)  recursion stack  // O(n) recursion stack and O(n) for temp list
}
