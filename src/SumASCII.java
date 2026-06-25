
public class SumASCII {
	public static int[] sum(String s) {
		int upperSum = 0;
		int lowerSum = 0;
		for (char c : s.toCharArray()) {
			if (Character.isUpperCase(c)) {
				upperSum += (int) c;
			} else if (Character.isLowerCase(c)) {
				lowerSum += (int) c;
			}
		}
		return new int[] { upperSum, lowerSum };
	}

	public static void main(String[] args) {
		String s = "Hello world";
		 int[] result = sum(s);
		System.out.println("uppercase sum" +result[0]) ;
		System.out.println("lowercase sum" +result[1]) ;
	}

}
