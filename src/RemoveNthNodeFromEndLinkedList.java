
public class RemoveNthNodeFromEndLinkedList {
	private static ListNode removeNthNode(ListNode head, int n) {
		// create a dummy node
		ListNode dummy = new ListNode(-1);
		dummy.next = head;

		// Create two ptrs
		ListNode firstPtr = dummy;
		ListNode secondPtr = dummy;

		// Move ptr1 n spaces ahead
		for (int i = 0; i < n; i++) {
			secondPtr = secondPtr.next;
		}

		// Move till second ptr not point to null
		while (secondPtr.next != null) {
			firstPtr = firstPtr.next;
			secondPtr = secondPtr.next;
		}

		// Remove the next from first ptr
		firstPtr.next = firstPtr.next.next;
		return dummy.next;

	}
	
	//TC:O(n)
	//SC:O(1)
}
