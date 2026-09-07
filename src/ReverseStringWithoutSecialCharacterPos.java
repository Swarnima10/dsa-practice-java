
public class ReverseStringWithoutSecialCharacterPos {
	public static String reverse(String str) {
		char[] ch = str.toCharArray();
		int left = 0;
		int right = ch.length - 1;
		while (left < right) {
			if (!Character.isLetter(ch[left])) {
				left++;
			} else if (!Character.isLetter(ch[right])) {
				right--;
			} else {
				char temp = ch[left];
				ch[left] = ch[right];
				ch[right] = temp;
				left++;
				right--;
			}
		}
		return new String(ch);
	}

	public static void main(String[] args) {
		String str = "a,b$c";

		System.out.println(reverse(str));
	}
}

//TC:O(n)
//SC:O(1)
