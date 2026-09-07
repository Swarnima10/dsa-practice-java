
public class KthElementOf2SortedArrays {
	public static double median(int[] a, int[] b, int n1, int n2, int k) {
		if (n1 > n2)
			return median(b, a, n2, n1, k);
		int left = k;
		int low = Math.max(0, k - n2);
		int high = Math.min(k, n1);
		while (low <= high) {
			int mid1 = low + (high - low) / 2;
			int mid2 = left - mid1;
			int l1 = Integer.MIN_VALUE;
			int l2 = Integer.MIN_VALUE;
			int r1 = Integer.MAX_VALUE;
			int r2 = Integer.MAX_VALUE;
			if (mid1 < n1) {
				r1 = a[mid1];
			}
			if (mid2 < n2) {
				r2 = b[mid2];
			}
			if (mid1 > 0) {
				l1 = a[mid1 - 1];
			}
			if (mid2 > 0) {
				l2 = b[mid2 - 1];
			}
			if (l1 <= r2 && l2 <= r1) {
				return Math.max(l1, l2);
			} else if (l1 > r2) {
				high = mid1 - 1;
			} else {
				low = mid1 + 1;
			}
		}
		return 0.0;

	}

}
//Time Complexity: O(log(min(n1, n2)))
//Space Complexity: O(1)
