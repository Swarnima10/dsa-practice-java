import java.util.HashMap;
import java.util.Map;

public class RansomNote {
	public boolean canConstruct(String ransomNote, String magazine) {
		if (ransomNote.length() > magazine.length()) {
			return false;
		}
		int[] freq = new int[26];
		for (char c : magazine.toCharArray()) {
			freq[c - 'a']++;
		}
		for (char ch : ransomNote.toCharArray()) {
			if (--freq[ch - 'a'] < 0) {
				return false;
			}
		}
		return true;

	}
}

//TC:O(m+n) //m: size of ransomeNote, n:size of magazine
//SC: O(26)

class HashMapSolution{
	public boolean canConstruct(String ransomNote, String magazine) {
		Map<Character, Integer> count = new HashMap<>();
		for(char ch: magazine.toCharArray()) {
			count.put(ch, count.getOrDefault(ch, 0)+1);
			
		}
		for(char c: ransomNote.toCharArray()) {
			int freq = count.getOrDefault(c, 0);
			if(freq ==0) {
				return false;
			}
			count.put(c, freq-1);
		}
		return true;
		
	}
}

/*Time Complexity
Building the map: O(m)
Checking the note: O(n)

Total: O(m + n)

Space Complexity

The map stores frequencies for distinct characters.

Worst case: O(k)

where k is the number of unique characters.*/
