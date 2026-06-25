
public class ConsecutiveOne {
	public static void main(String[] args) {
		int[] arr = { 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 1, 1, 1 };
		int result = maxConsecutiveOne(arr);
		System.out.println(result);

	}

	private static int maxConsecutiveOne(int[] arr) {
		int count = 0;
		int max = 0;
		for (int num : arr) {
			if (num == 1) {
				count += 1;
				max = Math.max(max, count);
			} else {
				count = 0;
			}
		}
		return max;
	}

}

//TC:O(n)
//SC:O(1)
