
public class KthMissingPositive {
	public int findKthPositive(int[] arr, int k) {
		int left = 0;
		int right = arr.length-1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			int missing = arr[mid] - (mid + 1);
			if (missing < k) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return left + k;

	}
}

//TC:O(log n)
//sc:o(1)

class LinearSolution {
    public int findKthPositive(int[] arr, int k) {

        for (int num : arr) {
            if (num <= k) {
                k++;
            } else {
                break;
            }
        }

        return k;
    }
}
