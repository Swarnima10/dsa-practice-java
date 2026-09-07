//Find repeating and missing numbers
public class FindMissingAndRepeatingNumber {
	public static void findMissingAndRepeating(int[] nums) {
		int n = nums.length;
		int[] count = new int[n + 1];
		for (int num : nums) {
			count[num]++;
		}
		int repeating = -1;
		int missing = -1;
		for (int i = 1; i < count.length; i++) {
			if (count[i] == 2) {
				repeating = i;
			} else if (count[i] == 0) {
				missing = i;
			}
			if (repeating != -1 && missing != -1) {
				break;
			}
		}
		System.out.println("Repeating = " + repeating);
		System.out.println("Missing = " + missing);
	}
}
// TC:O(2N)
// SC:O(n)

class OptimalSolution {
	public static void findMissingAndRepeating(int[] nums) {
		long n = nums.length;
		long sN = (n * (n + 1)) / 2;
		long s2N = (n * (n + 1) * (2 * n + 1)) / 6;
		long s = 0;
		long s2 = 0;
		for (int num : nums) {
			s += num;
			s2 += (long) num * num;
		}
		long val1 = s - sN;

		// x² - y²
		long val2 = s2 - s2N;

		// x + y
		val2 = val2 / val1;

		// Repeating Number (x)
		long repeating = (val1 + val2) / 2;

		// Missing Number (y)
		long missing = repeating - val1;

		System.out.println("Repeating = " + repeating);
		System.out.println("Missing = " + missing);
	}

	public static void main(String[] args) {

		int[] nums = { 4, 3, 6, 2, 1, 1 };

		findMissingAndRepeating(nums);
	}
}

//TC:O(n)
//SC:O(1)
