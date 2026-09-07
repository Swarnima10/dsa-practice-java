import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//Given a string s amd a dictionary worddict.Determine if the string s can be segmented as space separated dictionary words
public class WordBreak {
	public static boolean wordBreak(String s, List<String> wordDict) {
		Set<String> wordSet = new HashSet<>(wordDict);
		int maxLen = 0;
		for (String word : wordDict) {
			maxLen = Math.max(maxLen, word.length());
		}
		int n = s.length();
		boolean[] dp = new boolean[n + 1];
		dp[0] = true;

		for (int i = 1; i <= n; i++) {
			for (int j = i - 1; j >= Math.max(0, i - maxLen); j--) {
				if (dp[j] && wordSet.contains(s.substring(j, i))) {
					dp[i] = true;
					break;
				}
			}
		}
		return dp[n];
	}

	public static void main(String[] args) {
		String word = "catsandog";
		List<String> wordDict = Arrays.asList("cats", "dog", "sand", "and", "cat");
		boolean result = wordBreak(word, wordDict);
		System.out.print(result);
		
		// TC:qwO(n × maxLen²)
		//Space Complexity: O(n)

	}

}
