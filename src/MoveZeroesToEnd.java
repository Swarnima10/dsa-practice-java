
public class MoveZeroesToEnd {
	public static void moveZeroes(int[] arr) {
		int size = arr.length;
		if (size == 0 || size == 1) {
			return;
		} else {
			int nz = 0, z = 0;
			while (nz < size) {
				if (arr[nz] != 0) {
					int temp = arr[nz];
					arr[nz] = arr[z];
					arr[z] = temp;
					nz++;
					z++;
				} else {
					nz++;
				}

			}
		}
	}

	public static void main(String[] args) {
		int[] arr = { 1, 0, 2, 3, 0, 4, 0 };
		moveZeroes(arr);
		for (int i : arr) {
			System.out.print(i);
		}
	}
	// TC: 0(n)
	// SC: O(1)
}
