public class ValidWordAbbreviation {

	public boolean validWordAbbreviation(String word, String abbr) {

		if (word == null || abbr == null) {
			return false;
		}

		int a = 0; // pointer for word
		int b = 0; // pointer for abbr

		while (a < word.length() && b < abbr.length()) {

			if (Character.isDigit(abbr.charAt(b))) {

				// leading zeros are invalid
				if (abbr.charAt(b) == '0') {
					return false;
				}

				int total = 0;

				while (b < abbr.length() && Character.isDigit(abbr.charAt(b))) {
					total = total * 10 + (abbr.charAt(b) - '0');
					b++;
				}

				a += total;

			} else {

				if (a >= word.length() || word.charAt(a) != abbr.charAt(b)) {
					return false;
				}

				a++;
				b++;
			}
		}

		return a == word.length() && b == abbr.length();
	}
}

//Time Complexity: O(n + m)
//Space Complexity: O(1)