import java.util.Stack;

public class ReverseLinkedListUsingStack {
	public static ListNode reverseWithStack(ListNode head) {
		Stack<Integer> stack = new Stack<>();
		while(head!=null) {
			stack.push(head.val);
			head= head.next;
		}
		
		ListNode reverseList = new ListNode(Integer.MIN_VALUE);
		ListNode ptr = reverseList;
		
		while(!stack.isEmpty()) {
			ptr.next = new ListNode(stack.pop());
			ptr=ptr.next;
		}
		
		return reverseList.next;
		
	}
	public static void main(String[] args) {
		ListNode head = new ListNode(1);
		head.next = new ListNode(0);
		head.next.next = new ListNode(1);
		 
		System.out.print(reverseWithStack(head));
	}

}


