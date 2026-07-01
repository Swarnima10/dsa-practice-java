
public class MajorityElement {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 1, 1, 1, 1, 4, 1, 2, 2 };
		int element = majorityElement(arr);
		System.out.println("Majority Element: " + element);
	}

	private static int majorityElement(int[] arr) {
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

}
