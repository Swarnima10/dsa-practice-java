import java.util.HashSet;
import java.util.Set;
//if duplicates found return true else false
public class CheckDuplicates {
	public static boolean checkDuplicates(int[] nums) {
		HashSet<Integer> seenNumbers = new  HashSet<>();
		for(int num: nums) {
			if(seenNumbers.contains(num)) {
				return true;
			}
			seenNumbers.add(num);
		}
		return false;
	}
	
	public static void main(String[] args) {
		int[] nums = {1,1,3,4,5,6};
		boolean result = checkDuplicates(nums);
		System.out.print(result);
	}
	
	//TC: O(n)
	//SC: O(n)

}
