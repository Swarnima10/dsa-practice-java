import java.util.Arrays;

//Brute Force
public class MergeTwoSortedArrays {
	public static void merge(long[] arr1, long[] arr2, int n, int m) {
		long[] arr3 = new long[n + m];
		int left = 0;
		int right = 0;
		int index = 0;
		while (left < n && right < m) {
			if (arr1[left] <= arr2[right]) {
				arr3[index++] = arr1[left++];
			} else {
				arr3[index++] = arr2[right++];
			}
		}
		while (left < n) {
			arr3[index++] = arr1[left++];
		}
		while (right < m) {
			arr3[index++] = arr2[right++];
		}

		for (int i = 0; i < n + m; i++) {
			if (i < n) {
				arr1[i] = arr3[i];
			} else {
				arr2[i - n] = arr3[i];
			}
		}

	}
}

// TC:O(n+m)
// SC:O(n+m)

// Better Solution

class Solution1 {
	public static void merge(long[] arr1, long[] arr2, int n, int m) {
		int left = n - 1;
		int right = 0;
		while (left >= 0 && right < m) {
			if (arr1[left] > arr2[right]) {
				long temp = arr1[left];
				arr1[left] = arr2[right];
				arr2[right] = temp;
				left--;
				right++;
			} else {
				break;
			}
		}
		Arrays.sort(arr1);
		Arrays.sort(arr2);

	}
}

// TC: O(min(n,m) + n log n + m log m)
// SC:O(1)

// Optimal Solution: Gap method

class GapMethod {
	public static void merge(long[] arr1, long[] arr2, int n, int m) {
		int len = n + m;
		int gap = (len / 2) + (len % 2);
		while (gap > 0) {
			int left = 0;
			int right = left + gap;
			while (right < len) {
				// arr1 left arr2 right
				if (left <= n && right <= m) {
					swapIfGreater(arr1, arr2, left, right - n);
				}
				// arr1 right arr2 right
				else if (left >= n) {
					swapIfGreater(arr1, arr2, left - n, right - n);
				}
				// arr1 left arr2 left
				else {
					swapIfGreater(arr1, arr2, left, right);
				}
				left++;
				right++;
			}
			if (gap == 1) {
				break;
			}
			gap = (gap / 2) + (gap % 2);
		}
	}

	public static void swapIfGreater(long[] arr1, long[] arr2, int ind1, int ind2) {
		if (arr1[ind1] > arr2[ind2]) {
			long temp = arr1[ind1];
			arr1[ind1] = arr2[ind2];
			arr2[ind2] = temp;
		}
	}
}

// TC:O((n + m) * log(n + m))
// SC:O(1)
