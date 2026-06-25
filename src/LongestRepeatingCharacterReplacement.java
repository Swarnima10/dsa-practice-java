
public class LongestRepeatingCharacterReplacement {
	private static int characterReplacement(String s, int k) {
		int left = 0;
		int maxFrequency = 0;
		int maxWindow = 0;
		int[] freq = new int[26];
		for (int right = 0; right < s.length(); right++) {
			freq[s.charAt(right) - 'A']++;
			maxFrequency = Math.max(maxFrequency, freq[s.charAt(right) - 'A']);
			int windowSize = right - left + 1;
			if (windowSize - maxFrequency > k) {
				freq[s.charAt(left) - 'A']--;
				left++;
			}
			windowSize = right - left + 1;
			maxWindow = Math.max(maxWindow, windowSize);
		}
		return maxWindow;

	}

	public static void main(String[] args) {
		String s = "AABABCC";
		int k = 2;
		int result = characterReplacement(s, k);
		System.out.print(result);
	}
	//TC:O(n)
	//SC:O(1)
}