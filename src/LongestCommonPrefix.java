import java.util.Arrays;

public class LongestCommonPrefix {
	public static String longestCommonPrefix(String[] strs) {
		  if (strs == null || strs.length == 0) return "";
		Arrays.sort(strs);
		StringBuilder sb = new StringBuilder();
		char[] first = strs[0].toCharArray();
		char[] last = strs[strs.length - 1].toCharArray();

		 for (int i = 0; i < Math.min(first.length, last.length); i++) {
			if (first[i] != last[i]) {
				break;
			}
			sb.append(first[i]);
		}

		return sb.toString();
	}

	public static void main(String[] args) {
		String[] strs = { "club", "clap", "clove" };
		String result = longestCommonPrefix(strs);
		System.out.print(result);
	}
	//Time:
	//Sorting → O(n log n)
	//Comparison → O(m)

	//👉 Total: O(n log n × m)
	
	//SC:O(m + log n)
}
