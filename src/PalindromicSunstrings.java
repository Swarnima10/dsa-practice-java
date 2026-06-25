//Given a string s return the number of palindromic substrings in it
public class PalindromicSunstrings {
	public static int palindromicSubstring(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			count += countPalindrome(s, i, i); // for odd length
			count += countPalindrome(s, i, i + 1); // for even  length

		}
		return count;
	}

	private static int countPalindrome(String s, int left, int right) {
		int count = 0;
		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			count++;
			left--;
			right++;
		}
		return count;

	}

	public static void main(String[] args) {
		String s = "abbac";
		int result = palindromicSubstring(s);
		System.out.print(result);
	}
	
	//TC: O(n^2) // for ech index -> expand upto n
	//SC: O(1) //no extra space used
}
