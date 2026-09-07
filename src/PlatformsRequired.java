import java.util.Arrays;

public class PlatformsRequired {
	int minPlatforms(int[] arr, int[] dep) {
		Arrays.sort(arr);
		Arrays.sort(dep);
		int i = 0;
		int j = 0;
		int platforms = 0;
		int maxPlatforms = 0;
		while (i < arr.length) {
			if (arr[i] <= dep[j]) {
				platforms++;
				maxPlatforms = Math.max(maxPlatforms, platforms);
				i++;
			} else {
				platforms--;
				j++;
			}
		}
		return maxPlatforms;
	}

}

//TC:2(O(NLOGN)+O(n))
//SC:O(1)
