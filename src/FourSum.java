import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSum {
	public static List<List<Integer>> fourSum(int[] arr, int target) {
		List<List<Integer>> list = new ArrayList<>();
		if (arr == null || arr.length < 4) {
			return list;
		}
		Arrays.sort(arr);
		for (int i = 0; i < arr.length - 3; i++) {
			if (i > 0 && arr[i] == arr[i - 1])
				continue;
			for (int j = i + 1; j < arr.length - 2; j++) {
				if (j > i + 1 && arr[j] == arr[j - 1])
					continue;
				int left = j + 1;
				int right = arr.length - 1;
				while (left < right) {
					long sum =  (long) arr[i] + arr[j] + arr[left] + arr[right];
					if (sum == target) {
						list.add(Arrays.asList(arr[i], arr[j], arr[left], arr[right]));
						while (left < right && arr[left] == arr[left + 1]) {
							left++;
						}
						while (left < right && arr[right] == arr[right - 1]) {
							right--;
						}
						left++;
						right--;
					}
					else if (sum < target) {
						left++;
					} else {
						right--;
					}

				}
			}
		}
		return list;

	}
}
