
public class CheckAnagrams {
	public static boolean checkAnagrams(String s, String t) {
		if(s.length() != t.length()) {
			return false;
		}
		int[] charsCount = new int[26];
		for (int i=0;i<s.length();i++) {
			charsCount[s.charAt(i)-'a']++;
			charsCount[t.charAt(i)-'a']--;
		}
		for(int count : charsCount) {
			if(count!=0) {
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		String s ="cart";
		String t = "taro";
		boolean result = checkAnagrams(s, t);
		System.out.print(result);
	}
	
	//TC: 0(n)
	//SC: O(1)
	

}
