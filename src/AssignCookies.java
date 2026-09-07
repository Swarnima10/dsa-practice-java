import java.util.Arrays;

public class AssignCookies {
	public int findContentChildren(int[] greed, int[] cookies) {
		Arrays.sort(greed);
		Arrays.sort(cookies);
		int child = 0;
		int cookie = 0;
		while (child < greed.length && cookie < cookies.length) {
			if (cookies[cookie] >= greed[child]) {
				child++;
			}
			cookie++;
		}
		return child;
	}

}
//Time: O(n log n + m log m)
//Space: O(1) (excluding the sorting implementation)