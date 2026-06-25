import java.util.HashSet;
import java.util.Set;



//Minimum deletions to make character frequency unique
public class MinimumDeletions {
	public static int minDeletion(String s) {
		int[] freq = new int[26];
		for (int i = 0; i < s.length(); i++) {
			freq[s.charAt(i) - 'a']++;
		}
		Set<Integer> occupiedFrequencies = new HashSet<>();
		int requiredDeletions = 0;
		for (int i = 0; i < 26; i++) {
			int currFreq = freq[i];
			while (currFreq > 0) {
				if (occupiedFrequencies.contains(currFreq)) {
					currFreq--;
					requiredDeletions++;
				} else {
					break;
				}
			}
			if (currFreq != 0) {
				occupiedFrequencies.add(currFreq);
			}
		}
		return requiredDeletions;

	}

	public static void main(String[] args) {
		String s = "aaccbcdddbfdefa";
		int result = minDeletion(s);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(1)

}
