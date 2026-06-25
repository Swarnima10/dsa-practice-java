
public class BuyAndSellStock {
	public static int maxProfit(int[] prices) {
		int maxProfit = 0;
		int min = prices[0];
		for (int i = 0; i < prices.length; i++) {
			if (prices[i] < min) {
				min = prices[i];
			}
			maxProfit = Math.max(maxProfit, prices[i] - min);
		}
		return maxProfit;
	}

	public static void main(String[] args) {
		int[] prices = { 7, 1, 5, 6, 3 };
		int result = maxProfit(prices);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(1)
}
