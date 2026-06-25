import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    public static int longest(int[] nums) {
        Set<Integer> set = new HashSet<>();

        // Add all elements
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // start only if it's the beginning of sequence
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // expand forward
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        int[] arr = { 100, 4, 200, 1, 3, 2 };
        System.out.println(longest(arr)); // 3 → (-1,0,1)
    }
    
    //Time: O(n)
   // Space: O(n)
}