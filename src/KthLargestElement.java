import java.util.PriorityQueue;

public class KthLargestElement {
	public static int findKLargest(int[] nums, int k) {
		PriorityQueue<Integer> queue = new PriorityQueue<>();
		for (int num : nums) {
			queue.offer(num);
			if (queue.size() > k) {
				queue.poll();
			}
		}
		return queue.peek();

	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 4, 3, 7, 6, 8 };
		int k = 2;
		System.out.print(findKLargest(nums, k));
	}

}
