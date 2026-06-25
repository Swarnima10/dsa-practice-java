import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
	public static List<List<String>> groupAnagrams(String[] strs) {
		if (strs == null || strs.length == 0) {
			return new ArrayList<>();
		}

		Map<String, List<String>> frequencyMap = new HashMap<>();
		for (String str : strs) {
			String frequencyString = getFrequency(str);
			if (frequencyMap.containsKey(frequencyString)) {
				frequencyMap.get(frequencyString).add(str);
			} else {
				List<String> strList = new ArrayList<>();
				strList.add(str);
				frequencyMap.put(frequencyString, strList);
			}
		}
		return new ArrayList<>(frequencyMap.values());
	}

	private static String getFrequency(String str) {
		// TODO Auto-generated method stub

		int[] freq = new int[26];
		StringBuilder sb = new StringBuilder("");
		for (char c : str.toCharArray()) {
			freq[c - 'a']++;
		}

		char c = 'a';
		for (int i : freq) {
			sb.append(c);
			sb.append(i);
			c++;
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		String[] str = { "eat", "tea", "tan", "ate", "bat", "nat" };
		List<List<String>> resultString = groupAnagrams(str);
		System.out.print(resultString);

	}
	
	//TC:O(n*k)
	//SC:O(n*k)
	//n = number of strings
	//k = max length of a string
}
