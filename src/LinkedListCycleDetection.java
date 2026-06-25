
public class LinkedListCycleDetection {
	public static boolean cycleDetection(ListNode head) {
		ListNode slowPtr = head;
		ListNode fastPtr = head;

		while (slowPtr != null && fastPtr != null && fastPtr.next != null) {
			slowPtr = slowPtr.next;
			fastPtr = fastPtr.next.next;
			if (slowPtr == fastPtr) {
				return true;
			}

		}
		return false;
	}
	
	//TC:O(n)
	//SC:O(1)
}
