

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//Input: events = [[1,2],[2,3],[3,4]]Output: 3
//Input: events= [[1,2],[2,3],[3,4],[1,2]]Output: 4
//[1,2] [1,2], [1,2] ->
public class MaxEvents {
	public static int maxEvents(int[][] events) {
		Arrays.sort(events, (a, b) -> a[1] - b[1]);
		// int day = 1;
		//int n = events.length;
		int attend_events = 0;

		Set<Integer> occupiedDays = new HashSet<>();
		for (int[] event : events) {
			int start = event[0];
			int end = event[1];
			for (int day = start; day <= end; day++) {
				if (!occupiedDays.contains(day)) {
					occupiedDays.add(day);
					attend_events++;
					break;

					
				}
			}
		}
		return attend_events;

	}
	public static void main(String[] args) {
		int[][] events = {{1,2},{1,2},{1,2}};
		System.out.println(maxEvents(events));
	}

}
