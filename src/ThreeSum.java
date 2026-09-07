import java.util.*;

public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        
        if (arr == null || arr.length < 3) return result;

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {

            // Skip duplicate for i
            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                if (sum == target) {
                    result.add(Arrays.asList(arr[i], arr[left], arr[right]));

                    // Skip duplicates for left
                    while (left < right && arr[left] == arr[left + 1]) left++;

                    // Skip duplicates for right
                    while (left < right && arr[right] == arr[right - 1]) right--;

                    left++;
                    right--;

                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        System.out.println(threeSum(arr, 1));
    }
}//TC:O(n^2)
//SC:O(1)