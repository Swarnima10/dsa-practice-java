import java.util.Arrays;

public class AggressiveCows {
	static int aggressiveCows(int[] stalls, int k) {
		Arrays.sort(stalls);
		int low = 0;
		int high = stalls[stalls.length - 1] - stalls[0];
		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (placeCows(stalls, mid, k)) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		return high;

	}

	private static boolean placeCows(int[] stalls, int distance, int cows) {
		int count = 1;
		int last = stalls[0];
		for (int i = 1; i < stalls.length; i++) {
			if (stalls[i] - last >= distance) {
				count++;
				last = stalls[i];
			}
			if (count >= cows) {
				return true;
			}
		}
		return false;

	}

}
// TC: O(N log N + N log(maxPosition - minPosition))
// SC: O(1) auxiliary space (excluding sorting space).
