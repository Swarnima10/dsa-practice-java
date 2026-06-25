import java.util.*;

public class MaximumEqualFrequency {

    public static int maxEqualFreq(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        Map<Integer, Integer> count = new HashMap<>();

        int maxFreq = 0;
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            int oldFreq = freq.getOrDefault(num, 0);
            int newFreq = oldFreq + 1;
            freq.put(num, newFreq);

            // Update count map
            if (oldFreq > 0) {
                count.put(oldFreq, count.get(oldFreq) - 1);
            }
            count.put(newFreq, count.getOrDefault(newFreq, 0) + 1);

            maxFreq = Math.max(maxFreq, newFreq);

            int total = i + 1;

            // Case 1: all freq = 1
            if (maxFreq == 1) {
                result = total;
            }
            // Case 2: one freq = 1
            else if (count.getOrDefault(1, 0) == 1 &&
                    count.get(maxFreq) * maxFreq + 1 == total) {
                result = total;
            }
            // Case 3: one element with maxFreq
            else if (count.get(maxFreq) == 1 &&
                    count.getOrDefault(maxFreq - 1, 0) * (maxFreq - 1) + maxFreq == total) {
                result = total;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,2};
        System.out.println(maxEqualFreq(nums)); // Output: 5
    }
    //TC:O(n)
    //SC:O(n)
}