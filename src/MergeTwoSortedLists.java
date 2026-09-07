
public class MergeTwoSortedLists {
	public static ListNode2 mergeTwoLists(ListNode2 list1, ListNode2 list2) {
		ListNode2 dummy = new ListNode2(-1);
		ListNode2 tail = dummy;

		while (list1 != null && list2 != null) {
			if (list1.val <= list2.val) {
				tail.next = list1;
				list1 = list1.next;
			} else {
				tail.next = list2;
				list2 = list2.next;
			}
			tail = tail.next;
		}
		if (list1 != null) {
			tail.next = list1;
		}
		if (list2 != null) {
			tail.next = list2;
		}
		return dummy.next;
	}
}
//TC:O(n+m)
//SC:O(1)

class ListNode2 {
	int val;
	ListNode2 next;

	ListNode2(int val) {
		this.val = val;
	}
}
