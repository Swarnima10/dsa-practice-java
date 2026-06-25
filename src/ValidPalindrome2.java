//Given a string check whether by deleting one character it will become a palindrome, if it then return true or else false
public class ValidPalindrome2 {
	public static boolean validPalindrome2(String s) {
		int left = 0;
		int right = s.length() - 1;
		while (left < right) {
			if (s.charAt(left) == s.charAt(right)) {
				left++;
				right--;
			} else {
				return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
			}
		}
		return true;

	}

	private static boolean isPalindrome(String s, int left, int right) {

		while (left < right) {
			if (s.charAt(left) == s.charAt(right)) {
				left++;
				right--;
			} else {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		String s = "rotaxtor";
		boolean result = validPalindrome2(s);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(1)

}
