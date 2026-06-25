import java.util.Stack;

//for every opening bracket add its equivalent closing bracket in stack
//for every closing bracket, just look at the top of stack.If same pop
//else return false
public class ValidParenthesis {
	public static boolean valid(String s) {
		Stack<Character> stack = new Stack<>();
		for (char ch : s.toCharArray()) {
			if (ch == '(') {
				stack.push(')');
			} else if (ch == '{') {
				stack.push('}');
			} else if (ch == '[') {
				stack.push(']');
			} else if (stack.isEmpty() || stack.pop() != ch) {
				return false;
			}
		}
		return stack.isEmpty();
	}

	public static void main(String[] args) {
		String s = "()[]{}";
		boolean result = valid(s);
		System.out.print(result);
	}
	
	//Time: O(n)
	//Space: O(n) (worst case all opening)

}
