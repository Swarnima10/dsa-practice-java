
public class Check_Palindrome {
	public static boolean checkPalindrome(String str) {
		int left =0, right = str.length()-1;
		while(left < right) {
			if(str.charAt(left)!= str.charAt(right)) {
				return false;
			}
			left ++;
			right--;
		}
		return true;
	}
	
	public static void main(String[] args) {
		String str = "chaahc";
		System.out.println(checkPalindrome(str));
		boolean isPalindrome = str.equals(new StringBuilder(str).reverse().toString());
		System.out.print(isPalindrome);
	}
	
	//TC:O(n)
	//SC:O(1)
	
}
