
public class LongestZeroSequence {
	public static int longestZeroSequence(int n) {
		int max = 0;
		int count = 0;
		while (n > 0 && (n & 1) == 0) {
			n >>= 1;
		}
		while (n > 0) {
			if ((n & 1) == 0) {
				count++;
			} else {
				max = Math.max(max, count);
				count = 0;
			}
			n >>= 1;
		}
		return max;
	}

	public static void main(String[] args) {
		System.out.println(longestZeroSequence(9)); // 2
		System.out.println(longestZeroSequence(20)); // 1
	}
}
