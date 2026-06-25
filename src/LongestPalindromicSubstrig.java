/*Given a string s, find the longest palindrome substring in s.

If there are multiple valid substrings, find the first one.

Example
s: “mississippi”

Longest palindrome substring: “ississi”*/
public class LongestPalindromicSubstrig {

    public static String longestPalindromicSubstring(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }

        String LPS = ""; // at least 1 char

        for (int i = 0; i < str.length(); i++) {

            // 🔹 Odd length palindrome (center = i)
            int low = i;
            int high = i;

            while (low >= 0 && high < str.length() &&
                   str.charAt(low) == str.charAt(high)) {

                String palindrome = str.substring(low, high + 1);
                if (palindrome.length() > LPS.length()) {
                    LPS = palindrome;
                }

                low--;
                high++;
            }

            // 🔹 Even length palindrome (center = i, i+1)
            low = i;
            high = i + 1;

            while (low >= 0 && high < str.length() &&
                   str.charAt(low) == str.charAt(high)) {

                String palindrome = str.substring(low, high + 1);
                if (palindrome.length() > LPS.length()) {
                    LPS = palindrome;
                }

                low--;
                high++;
            }
        }

        return LPS;
    }

    public static void main(String[] args) {
        String str = "mississippi";
        System.out.println(longestPalindromicSubstring(str)); // ississi
    }
}