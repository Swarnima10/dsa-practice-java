//You are given an array arr of non-negative integers.Return the minimum number of operations required to make all elements equal to 0.
/*In one operation:

Find the leftmost index i such that arr[i] > 0
Let x = arr[i]

Subtract x from all elements from index i to the end:

arr[j] = arr[j] - x   for all j ≥ i
The operation is valid only if all values remain ≥ 0*/

public class GreedySubtractionArray {
	public static int greedySubtraction(int[] arr) {
		if(arr.length == 0) {
			return 0;
		}
		int result = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > arr[i - 1]) {
				result += arr[i] - arr[i - 1];
			}
		}
		return result;
	}

	public static void main(String[] args) {
		int[] arr = { 3, 1, 2, 5 };
		int result = greedySubtraction(arr);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(n)

}
