
public class Sum2LinkedList {
	public static ListNode sum(ListNode l1, ListNode l2) {
		ListNode dummy = new ListNode(-1);
		ListNode curr = dummy;
		ListNode temp1 = l1;
		ListNode temp2 = l2;
		int carry = 0;
		int sum = 0;
		while (temp1 != null || temp2 != null || carry != 0) {
			sum = carry;
			if (temp1 != null) {
				sum += temp1.val;
				temp1 = temp1.next;
			}
			if (temp2 != null) {
				sum += temp2.val;
				temp2 = temp2.next;
			}
			carry = sum / 10;
			curr.next = new ListNode(sum % 10);
			curr = curr.next;

		}
		return dummy.next;
	}
}
