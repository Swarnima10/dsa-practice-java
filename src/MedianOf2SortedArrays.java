
public class MedianOf2SortedArrays {
	public static double median(int[] a, int[] b) {
		int n1 = a.length;
		int n2 = b.length;
		// Always perform binary search on the smaller array
		if (n1 > n2)
			return median(b, a);
		int low = 0;
		int high = n1;
		int left = (n1 + n2 + 1) / 2;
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
				if ((n1 + n2) % 2 == 1) {
					return Math.max(l1, l2);
				} else {
					return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
				}
			} else if (l1 > r2) {
				high = mid1 - 1;
			} else {
				low = mid1 + 1;
			}

		}
		return 0.0;

	}

	public static void main(String[] args) {
		int[] a = { 2, 4, 6 };
		int[] b = { 1, 3, 5 };

		System.out.println(median(a, b)); // 3.5
	}

}
//Time Complexity: O(log(min(n, m)))
//Space Complexity: O(1)
