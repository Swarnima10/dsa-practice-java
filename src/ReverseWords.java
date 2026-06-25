
public class ReverseWords {
	public static String reverseWords(String s) {
		String[] words = s.trim().split(" ");
		StringBuilder sb = new StringBuilder();
		for (int i = words.length - 1; i >= 0; i--) {
			sb.append(words[i]).append(" ");

		}
		return sb.toString().trim();

	}

	public static void main(String[] args) {
		String s = "I am Beautiful";
		String result = reverseWords(s);
		System.out.print(result);
	}
}
