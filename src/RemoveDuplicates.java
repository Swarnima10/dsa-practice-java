
public class RemoveDuplicates {
	public static int remove(int[] arr) {
		if (arr.length == 0) {
			return 0;
		}
		int i = 1;
		for (int j = 1; j < arr.length; j++) {
			if (arr[j] != arr[i - 1]) {
				arr[i] = arr[j];
				i++;
			}
		}
		return i;
	}
	
	public static void main(String[] args) {
		int[] arr = { 2, 2, 3, 3, 4, 6, 6 };
		int rd = remove(arr);
		for (int i = 0; i < rd; i++) {
			System.out.print(arr[i]);

		}
	}
}
