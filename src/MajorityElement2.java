import java.util.ArrayList;
import java.util.List;

public class MajorityElement2 {
	public static List<Integer> majorityElement(int[] arr) {
		List<Integer> list = new ArrayList<>();
		int cnt1 = 0, cnt2 = 0;
		int element1 = 0, element2 = 0;
		for (int i = 0; i < arr.length; i++) {
			if (cnt1 == 0 && arr[i] != element2) {
				cnt1 = 1;
				element1 = arr[i];
			} else if (cnt2 == 0 && arr[i] != element1) {
				cnt2 = 1;
				element2 = arr[i];
			} else if (arr[i] == element1) {
				cnt1++;
			} else if (arr[i] == element2) {
				cnt2++;
			} else {
				cnt1--;
				cnt2--;
			}

		}
		int cnt3 = 0;
		int cnt4 = 0;
		for (int i = 0; i < arr.length; i++) {
			if (element1 == arr[i])
				cnt3++;
			if (element2 == arr[i])
				cnt4++;
		}
		if (cnt3 > arr.length / 3) {
			list.add(element1);
		}
		if (cnt4 > arr.length / 3) {
			list.add(element2);
		}
		return list;
	}
}

//TC:O(n)
//SC:O(1)
