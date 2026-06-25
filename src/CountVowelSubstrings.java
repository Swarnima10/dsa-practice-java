import java.util.HashSet;
import java.util.Set;

public class CountVowelSubstrings {
	public static int countSubstrings(String s) {
		Set<Character> vowels = new HashSet<>();
		for (char c : "aeiou".toCharArray()) {
			vowels.add(c);
		}
		int count = 0;
		int n = s.length();
		for (int i = 0; i <= n - 3; i++) {
			if (vowels.contains(s.charAt(i)) || vowels.contains(s.charAt(i + 1)) || vowels.contains(s.charAt(i + 2)))
				
			count++;

		}
		return count;
	}

	public static void main(String[] args) {
		String s = "abcde";
		System.out.print(countSubstrings(s));
	}
}

//TC:(N-2)
//SC:O(1)
