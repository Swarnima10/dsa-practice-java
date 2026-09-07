
public class DeleteNodeInLinkedList {
	public static ListNode deleteFirstNode(ListNode head) {
		if (head == null) {
			return null;
		}
		return head.next;
	}

	public static ListNode deleteLastNode(ListNode head) {
		if (head == null || head.next == null) {
			return null;
		}
		ListNode ptr = head;
		while (ptr.next.next != null) {
			ptr = ptr.next;
		}
		ptr.next = null;
		return head;
	}

	public static ListNode deleteMiddleNode(ListNode head, int position) {
		if (head == null) {
			return null;
		}

		if (position == 1) {
			return head.next;
		}
		ListNode ptr = head;
		for (int i = 1; i < position - 1 && ptr.next != null; i++) {
	        ptr = ptr.next;
	    }

	    if (ptr.next != null) {
	        ptr.next = ptr.next.next;
	    }

	    return head;

	}

}
