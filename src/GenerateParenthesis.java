import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
	public static List<String> generate(int n){
		List<String> result = new ArrayList<>();
		backtrack("",0,0,n,result);
		return result;
	}

	private static void backtrack(String curr, int open, int close, int n, List<String> result) {
		if(curr.length() == 2*n) {
			result.add(curr);
			return;
		}
		if(open < n) {
			backtrack(curr+"(",open+1,close,n,result);
		}
		if(close<open) {
			backtrack(curr+")",open,close+1,n, result);
		}
		
		
	}
	public static void main(String[] args) {
        System.out.println(generate(3));
    }
	
	//TC:~ O(4^n / √n) or O(Cₙ × n) [catalyn number]
	//SC:O(Cₙ × n)
}
