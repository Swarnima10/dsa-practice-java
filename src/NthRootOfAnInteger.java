
public class NthRootOfAnInteger {
	public static int nthRoot(int n, int m) {
		int low = 1;
		int high = m;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			int result = power(mid, n, m);
			if (result == 0) {
				return mid;
			} else if (result == 1) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}

		}
		return -1;
	}

	private static int power(int mid, int n, int m) {
		long ans = 1;
		for (int i = 1; i <= n; i++) {
			ans *= mid;
			if (ans > m) {
				return 1;
			}
		}
		if (ans == m) {
			return 0;
		} else {
			return -1;
		}

	}

	public static void main(String[] args) {
		System.out.println(nthRoot(3, 27)); // 3
		System.out.println(nthRoot(4, 69)); // -1
	}
}
// TC: O(n × log m)
// SC: O(1)
