import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solutions {
	public static int[] KmostFrequesnt(int[] nums, int k) {
		Map<Integer,Integer> freqMap = new HashMap<>();
		for(int num:nums) {
			freqMap.put(num,freqMap.getOrDefault(num,0)+1);
		}
		List<Integer>[] buckets = new ArrayList[nums.length + 1];
		for(int key:freqMap.keySet()) {
			int freq = freqMap.get(key) ;
			if(buckets[freq] == null) {
				buckets[freq] = new ArrayList<Integer>();
			}
			buckets[freq].add(key);
				
		}
		
		int[] res = new int[k];
		int counter =0;
		for(int pos = buckets.length-1;pos>=0&& counter <k;pos--) {
			if(buckets[pos] !=null) {
				for(Integer num:buckets[pos]) {
					if(counter<k) {
						res[counter++] = num;
					}else {
						break;
					}
				}
			}
		}
		return res;
		
	}

}
