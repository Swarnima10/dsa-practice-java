import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKMostFrequentElements {
	public static int[] topKFrequentElements(int[] nums, int k) {
		Map<Integer, Integer> freqMap = new HashMap<>();
		for(int num:nums) {
			freqMap.put(num,  freqMap.getOrDefault(num,0)+1);
		}
		
		List<Integer>[] bucket = new List[nums.length+1];
		for(int key: freqMap.keySet()) {
			int freq = freqMap.get(key);
			if(bucket[freq] == null) {
				bucket[freq] = new ArrayList<Integer>();
			}
			bucket[freq].add(key);
		}
		
		int[]res = new int[k];
		int counter =0;
		for(int pos=bucket.length-1;pos>=0 && counter<k;pos--) {
			if(bucket[pos] !=null) {
				for (Integer num : bucket[pos]) {
				    if (counter < k) {
				        res[counter++] = num;
				    } else {
				        break;
				    }
				}
			}
		}
		return res;
	}
	
	public static void main(String[] args) {
		int[] nums = {1,1,1,1,2,2,3,3,4};
		int k=2;
		int[] result = topKFrequentElements(nums, k);
		System.out.print(Arrays.toString(result));
	}
	//TC: O(n)
	//SC: O(n)
}
