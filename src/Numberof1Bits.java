
public class Numberof1Bits {
	public static int countBits(int n) {
		int bits = 0;
		int mask = 1;
		for (int i = 0; i < 32; i++) {
			if ((mask & n) != 0) {
				bits++;
			}
			mask <<= 1;
		}
		return bits;
	}

	public static void main(String[] args) {
		int result = countBits(0b10110);
		System.out.print(result);
	}

}
