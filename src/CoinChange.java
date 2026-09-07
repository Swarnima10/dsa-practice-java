
public class CoinChange {
	public static int coinChange(int[] coins, int amount) {
		if (amount < 1) {
			return 0;
		}
		int[] minCoinsDP = new int[amount + 1];
		for (int i = 1; i <= amount; i++) {
			minCoinsDP[i] = Integer.MAX_VALUE;
			for (int coin : coins) {
				if (coin <= i && minCoinsDP[i - coin] != Integer.MAX_VALUE) {
					minCoinsDP[i] = Math.min(minCoinsDP[i], 1 + minCoinsDP[i - coin]);
				}

			}
		}
		return minCoinsDP[amount] == Integer.MAX_VALUE ? -1 : minCoinsDP[amount];
	}

	public static void main(String[] args) {
		int[] coins = { 1, 5, 6, 9 };
		int amount = 11;
		int result = coinChange(coins, amount);
		System.out.print(result);
	}
	
	//TC: O(amount × n) [n->no. of coins]
	//SC: O(amount)x
}
