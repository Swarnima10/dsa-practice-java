import java.util.Stack;

public class CelebrityProblem {
	public static int celebrity(int[][] arr) {
		int n = arr.length;
		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < n; i++) {
			stack.push(i);
		}
		while (stack.size() > 1) {
			int i = stack.pop();
			int j = stack.pop();
			if (arr[i][j] == 0) {
				stack.push(i);
			} else {
				stack.push(j);
			}
		}
		int celeb = stack.pop();
		for (int i = 0; i < n; i++) {
			if (i != celeb && (arr[i][celeb] == 0 || arr[celeb][i] == 1)) {
				return -1;
			}
		}
		return celeb;

	}

	public static void main(String[] args) {
		int[][] arr = { { 0, 1, 0 }, { 0, 0, 0 }, { 0, 1, 0 } };

		System.out.println(celebrity(arr)); //

	}
	
	//TC:O(n)
	//SC:O(n)
}
