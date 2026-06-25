
public class RainWaterTrapping {
	public static int rainWater(int[] height) {
		int n = height.length;
		if (n == 0) {
			return 0;
		}
		int[] left_Max = new int[n];
		int[] right_max = new int[n];

		left_Max[0] = height[0];
		right_max[n - 1] = height[n - 1];
		for (int i = 1; i < n; i++) {
			left_Max[i] = Math.max(left_Max[i - 1], height[i]);
		}
		for (int i = n - 2; i >= 0; i--) {
			right_max[i] = Math.max(right_max[i + 1], height[i]);
		}
		int totalwater = 0;
		for (int i = 0; i < n; i++) {
			totalwater += Math.min(left_Max[i], right_max[i]) - height[i];
		}
		return totalwater;
	}

	public static void main(String[] args) {
		int[] heights = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
		int result = rainWater(heights);
		System.out.print(result);
	}
	
	//TC: O(n)
	//SC: O(n)
}
