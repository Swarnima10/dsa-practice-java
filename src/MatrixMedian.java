
public class MatrixMedian {
	public static int median(int[][] matrix, int R, int C) {
		int low = Integer.MAX_VALUE;
		int high = Integer.MIN_VALUE;
		for (int i = 0; i < R; i++) {
			low = Math.min(low, matrix[i][0]);
			high = Math.max(high, matrix[i][C - 1]);
		}
		int required = (R * C) / 2;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			int count = 0;
			for (int i = 0; i < R; i++) {
				count += upperBound(matrix[i], mid);
			}
			if (count <= required) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		return low;
	}

	private static int upperBound(int[] arr, int target) {
		int low = 0;
		int high = arr.length;
		while (low < high) {
			int mid = low + (high - low) / 2;
			if (arr[mid] <= target) {
				low = mid + 1;
			} else {
				high = mid;
			}

		}
		return low;
	}

	public static void main(String[] args) {

		int[][] matrix = { { 1, 3, 5 }, { 2, 6, 9 }, { 3, 6, 9 } };

		System.out.println(median(matrix, 3, 3)); // 5
	}

}
// TC:(logbase2(10^9) * n * (logbase2 m)(
// logbase2(10^9): binary search
// n * (logbase2 m) : black box: upperbound

// SC:O(1)