//waysTodecode[i]=waysToDecode[i-1](if new single digit is valid)+waysToDecode[i-2](if last two didits are valid)
public class DecodeWays {
	public static int numDecodings(String s) {
		int n = s.length();
		int[] dp = new int[n + 1];
		dp[0] = 1;
		dp[1] = s.charAt(0) == '0' ? 0 : 1;
		for (int i = 2; i <= n; i++) {
			int oneDigit = Integer.valueOf(s.substring(i - 1, i));
			int twoDigit = Integer.valueOf(s.substring(i - 2, i));

			if (oneDigit >= 1) {
				dp[i] += dp[i - 1];
			}
			if (twoDigit >= 10 && twoDigit <= 26) {
				dp[i] += dp[i - 2];
			}
		}
		return dp[n];

	}

	public static void main(String[] args) {
		String s = "122016";
		int result = numDecodings(s);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(n)
}
