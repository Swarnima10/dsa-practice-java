import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {
	public static List<List<Integer>> permutation(List<Integer> arrList) {
		List<List<Integer>> result = new ArrayList<>();
		backtrack(result, new ArrayList<>(), arrList);
		return result;

	}

	private static void backtrack(List<List<Integer>> result, ArrayList tempList, List<Integer> arrList) {
		if (tempList.size() == arrList.size()) {
			result.add(new ArrayList<>(tempList));
			return;
		}

		for (int num : arrList) {

			if (tempList.contains(num)) {
				continue;
			}
			tempList.add(num);
			backtrack(result, tempList, arrList);
			tempList.remove(tempList.size() - 1);
		}

	}

	public static void main(String[] args) {
		List<Integer> arrList = Arrays.asList(1, 2, 3);

		List<List<Integer>> result = permutation(arrList);

		System.out.println("All Permutations:");
		for (List<Integer> permutation : result) {
			System.out.println(permutation);
		}
	}
}

//TC: O(n!xn)
//SC:O(n)
