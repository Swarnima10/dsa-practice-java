import java.util.HashSet;
import java.util.Set;

public class LengthOfLongestSubstring {
	public static int longestSubstring(String s) {
		int maxlen = 0;
		int left = 0;
		Set<Character> set = new HashSet<>();
		for (int right = 0; right < s.length(); right++) {
			while (set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				left++;
			}
			set.add(s.charAt(right));
			maxlen = Math.max(maxlen, right - left + 1);
			//to print the string
			/*
			 if (right - left + 1 > maxLen) {
	                maxLen = right - left + 1;
	                start = left; // store start index
	            }
	        }

	        return s.substring(start, start + maxLen);*/
		}
		return maxlen;

	}

	public static void main(String[] args) {
		String s = "pwwkewxpw";
		int result = longestSubstring(s);
		System.out.print(result);

	}
	
	//TC:O(n)
	//SC:O(1) //since hashset will have max of 26 characters
	//SC:O(min(n, charset))

}
