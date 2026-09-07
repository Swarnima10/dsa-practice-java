
public class MajorityElementMooreAlgo {
	public static int findMajority(int[] arr) {
		int cnt = 0;
		int element = 0;
		for (int i = 0; i < arr.length; i++) {
			if (cnt == 0) {
				cnt = 1;
				element = arr[i];
			} else if (arr[i] == element) {
				cnt++;
			} else {
				cnt--;
			}
		}
		int cnt1 = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == element) {
				cnt1++;
			}
		}
		if (cnt1 > arr.length / 2) {
			return element;
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] arr = { 7, 7, 5, 7, 5, 1, 5, 7, 5, 5, 7, 7, 5, 5, 5, 5 };
		System.out.println(findMajority(arr));
	}
}

// TC:O(n)
// SC:O(1)
