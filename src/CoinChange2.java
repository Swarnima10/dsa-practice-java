public class CoinChange2 {

    public static int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];

        dp[0] = 1; // base case

        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }

        return dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 5;

        System.out.println(change(amount, coins)); // Output: 4
    }
    
  //TC: O(amount × n) [n->no. of coins]
  	//SC: O(amount)
}