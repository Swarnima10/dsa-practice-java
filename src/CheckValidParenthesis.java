
public class CheckValidParenthesis {

	public static boolean valid(String s) {
		int low = 0;
		int high = 0;
		for (char c : s.toCharArray()) {
			if (c == '(') {
				low++;
				high++;
			} else if (c == ')') {
				low--;
				high--;
			} else {
				low--;
				high++;
			}
			if (high < 0) {
				return false;
			}
			low = Math.max(low, 0);
		}
		return low == 0;
	}

	public static void main(String[] args) {
		String s = "(*))";
		System.out.println(valid(s));
	}
	// TC:O(n)
	// SC:O(1)

}
