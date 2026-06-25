import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
	public static int[] slidingWindow(int[] nums, int k) {
		int n = nums.length;
		Deque<Integer> deque = new ArrayDeque<>();
		int[] result = new int[n - k + 1];
		for (int i = 0; i < k; i++) {
			while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
				deque.pollLast();
			}
			deque.offerLast(i);
		}
		result[0] = nums[deque.peekFirst()];

		for (int i = k; i < n; i++) {
			if (deque.peekFirst() <= i - k) {
				deque.pollFirst();
			}

			while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
				deque.pollLast();
			}
			deque.offerLast(i);

			result[i - k + 1] = nums[deque.peekFirst()];
		}
		return result;
	}
	
	public static void main(String[] args) {
		int[] nums= {2,7,3,1,6,2,5,8,1,4};
		int k =4;
		int[] result = slidingWindow(nums, k);
		System.out.print(Arrays.toString(result));
		
	}
	
	//TC:O(n)
	//SC:O(k)
}
