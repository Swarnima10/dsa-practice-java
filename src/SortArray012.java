import java.util.Arrays;

//Dutch National Flag Algorithm,
public class SortArray012 {
	public static int[] sort(int[] array) {
		int low = 0, mid = 0, high = array.length - 1;
		while (mid <= high) {
			if (array[mid] == 0) {
				swap(array, low, mid);
				low++;
				mid++;
			} else if (array[mid] == 1) {
				mid++;

			} else if (array[mid] == 2) {
				swap(array, mid, high);
				high--;

			}
		}
		return array;
	}

	private static void swap(int[] array, int low, int mid) {
		int temp = array[low];
		array[low] = array[mid];
		array[mid] = temp;

	}

	public static void main(String[] args) {
		int[] arr = { 1, 0, 0, 1, 1, 2, 2, 0, 0, 1, 1, 2 };
		System.out.println(Arrays.toString(sort(arr)));
	}
}

// TC:O(n)
// SC:O(1)

// there is one more way but what you have is written is the optimal other way
// is to cnt0,cnt1,cnt2 then loop from ,cnt0, next from cnt0 to cnt0+cnt1,and
// then cnt0+cnt1 to n-1
class NextSolution {

	public void solution(int[] array) {
		int count0 = 0, count1 = 0, count2 = 0;

		for (int num : array) {
			if (num == 0)
				count0++;
			else if (num == 1)
				count1++;
			else
				count2++;
		}

		int index = 0;

		while (count0-- > 0)
			array[index++] = 0;

		while (count1-- > 0)
			array[index++] = 1;

		while (count2-- > 0)
			array[index++] = 2;
	}
}