class JewelStone {
	int weight, value;

	JewelStone(int weight, int value) {
		this.weight = weight;
		this.value = value;
	}
}

class Knapsack {
	int getMaxValue(JewelStone[] stones, int capacity) {
		int n = stones.length;
		int[] dp = new int[capacity + 1];
		for (int i = 0; i < n; i++) {
			int wt = stones[i].weight;
			int value = stones[i].value;

			for (int w = capacity; w >= wt; w--) {
				dp[w] = Math.max(dp[w], value + dp[w - wt]);
			}
		}
		return dp[capacity];

	}

	// Time: O(n * capacity)
	// Space: O(capacity)
}

class Solution {
	public int knapsack(int[] weight, int[] value, int capacity) {
		int n = weight.length;
		int[][] dp = new int[n + 1][capacity + 1];

		for (int i = 1; i <= n; i++) {
			for (int w = 0; w <= capacity; w++) {
				if (weight[i - 1] <= w) {
					dp[i][w] = Math.max(value[i - 1] + dp[i - 1][w - weight[i - 1]], dp[i - 1][w]);
				} else {
					dp[i][w] = dp[i - 1][w];
				}
			}
		}
		return dp[n][capacity];

	}
	
	//SC:O(n*capacity)
}
