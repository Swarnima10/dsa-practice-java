import java.util.Arrays;
import java.util.Comparator;

public class Second_Largest {
	public static int secondLargest(int[] arr) {
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		for (int i : arr) {
			if(i > largest) {
				secondLargest = largest;
				largest = i;
			}
			else if( i> secondLargest && i !=largest) {
				secondLargest = i;
				
			}
		}
		return secondLargest;
	}
	
	
	public static void main(String[] args) {
		int[] arr = {1,2,4,3,8,11,67,43};
		Arrays.sort(arr);
		System.out.println(secondLargest(arr));
		System.out.println(arr[arr.length-2]);
		
	}
	
	// TC: O(n)
	// SC: O(1)
}
