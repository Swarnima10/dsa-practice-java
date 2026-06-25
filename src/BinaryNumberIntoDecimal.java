//convert binary number into decimal in a linked list
public class BinaryNumberIntoDecimal {
	public static int binaryToDecimal(ListNode head) {
		int result = 0;
		while (head != null) {
			result = result * 2 + head.val;
			head = head.next;
		}
		return result;

	}

	public static void main(String[] args) {
		ListNode head = new ListNode(1);
		head.next = new ListNode(0);
		head.next.next = new ListNode(1);
		int result = binaryToDecimal(head);
		System.out.print(result);
	}

}

class ListNode {
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
	}
	
	//TC:O(n)
	//SC:O(1)
}
