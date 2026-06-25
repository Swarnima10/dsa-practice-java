
public class Missing_Number {
	public static int missingNumber(int[] arr) {
		int sum =0;
		for (int i=0;i<arr.length;i++) {
			sum= sum + arr[i];
		}
		int actualSum = arr.length *(arr.length+1)/2;
		int missingNumber = actualSum- sum;
		return missingNumber;
	}
	public static void main(String[] args) {
		int[] arr = {0,2,3,4,5,6,7,8};
		int result = missingNumber(arr);
		System.out.print(result);
	}
	
	//TC: 0(n)
	//SC:O(1)
}
