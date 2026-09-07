public class NextGreaterPermutation {

    public static int[] nextGreater(int[] nums) {

        // Step 1: Find the breakpoint
        int index = -1;

        for (int i = nums.length - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        // Step 2: If no breakpoint, reverse entire array
        if (index == -1) {
            reverse(nums, 0, nums.length - 1);
            return nums;
        }

        // Step 3: Find next greater element
        for (int i = nums.length - 1; i > index; i--) {
            if (nums[i] > nums[index]) {
                swap(nums, i, index);
                break;
            }
        }

        // Step 4: Reverse remaining part
        reverse(nums, index + 1, nums.length - 1);

        return nums;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 4, 3, 0, 0};

        nums = nextGreater(nums);

        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}

//TC:O(n)+o(n)+o(n)==o(n)
//sc:o(1)