
public class Count_Subset_Sum_Recrusion {
	public static int countSubsets(int[] arr, int sum, int i) {

		// Base conditions revise the diagram
		if (sum == 0) {
			return 1;
		}
		if (sum < 0) {
			return 0;
		}
		if (i == arr.length) {
			return 0;
		}

		return countSubsets(arr, sum - arr[i], i + 1) + countSubsets(arr, sum, i + 1);
	}

	public static void main(String[] args) {
		int[] arr = { 10, 5, 15, 20 };
		System.out.println(countSubsets(arr, 25, 0));
	}

	// TC: O(2^n)
	// SC: O(n) recursion stack
}
