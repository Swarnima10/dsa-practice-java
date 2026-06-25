import java.util.*;

public class MatchingSubsequence {

    public static int numMatchingSubseq(String s, String[] words) {

        // Buckets for each character
        Map<Character, Queue<String>> map = new HashMap<>();

        for (char c = 'a'; c <= 'z'; c++) {
            map.put(c, new LinkedList<>());
        }

        // Put all words in their starting bucket
        for (String word : words) {
            map.get(word.charAt(0)).offer(word);
        }

        int count = 0;

        // Traverse string s
        for (char c : s.toCharArray()) {
            Queue<String> queue = map.get(c);
            int size = queue.size();

            while (size-- > 0) {
                String word = queue.poll();

                // If this was the last character
                if (word.length() == 1) {
                    count++;
                } else {
                    // Move remaining substring to next bucket
                    map.get(word.charAt(1)).offer(word.substring(1));
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String s = "abcde";
        String[] words = {"a", "bb", "acd", "ace"};

        System.out.println(numMatchingSubseq(s, words)); // Output: 3
    }
    //TC:O(S + W × L²)
    //SC:O(W × L)
}