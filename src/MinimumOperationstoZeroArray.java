//You are given an array of non-negative integers.

/*In one operation:

You can choose any contiguous subarray
Subtract 1 from every element in that subarray

👉 You can repeat this operation as many times as you want.

🎯 Goal

Make all elements = 0 using the minimum number of operations.*/
public class MinimumOperationstoZeroArray {
	public static int minOperations(int[] arr) {
		int prev = 0;
		int result = 0;
		for (int num : arr) {
			if (num > prev) {
				result += num - prev;
			}
			prev = num;
		}
		return result;
	}

	public static void main(String[] args) {
		int[] arr = { 1, 3, 2, 5 };
		int result = minOperations(arr);
		System.out.print(result);
	}
	
	//TC:O(n)
	//SC:O(1)

}
