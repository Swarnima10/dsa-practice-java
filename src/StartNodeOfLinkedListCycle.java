
public class StartNodeOfLinkedListCycle {
	// start two points, fast moves 2 nodes at a time and slow moves 1
	// wait for them to meet
	// when they meet move fast pointer to head and then move both pointer at same
	// speed of 1 node at time
	// Now again when they meet that will always be the first position/start node of
	// the cycle
	public static ListNode startNode(ListNode head) {
		ListNode slow = head;
		ListNode fast = head;

		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if (slow == fast) {
				while (head != slow) {
					slow = slow.next;
					head = head.next;
				}
				return slow;
			}
		}
		return null;
	}
	
	//TC:O(n)
	//SC:O(1)

}
