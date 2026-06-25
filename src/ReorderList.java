/*
public class ReorderList {
	//*Find the midpoint
	//*Reverse the second half
	//*Join them again
	public static void reorderList(ListNode head) {
		if(head==null|| head.next==null) {
			return;
		}
		//Find the midpoint
		ListNode p1 = head;
		ListNode p2=head;
		while(p2.next!=null && p2.next.next!=null) {
			p1=p1.next;
			p2=p2.next.next;
		}
		
		//Reverse the second half
		ListNode premiddle = p1;
		ListNode precurrent =p1.next;
		while(precurrent.next!=null) {
			ListNode current = precurrent.next;
			precurrent.next = current.next;
			current.next = premiddle.next;
			premiddle.next=current;
		}
		
		//Start reordering
		p1=head;
		p2=premiddle.next;
		while(p1!=premiddle) {
			premiddle.next = p2.next;
			p2.next=p1.next;
			p1.next = p2;
			p1=p2.next;
			p2=premiddle.next;
		}
	}
	
	public static void main(String[] args) {
		ListNode
	}
}
*/

class ListNode1 {
    int val;
    ListNode1 next;

    ListNode1(int val) {
        this.val = val;
        this.next = null;
    }
}


public class ReorderList {

    public static void reorderList(ListNode1 head) {
        if (head == null || head.next == null) return;

        // 1. Find middle
        ListNode1 slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse second half
        ListNode1 second = reverse(slow.next);
        slow.next = null; // break the list

        // 3. Merge two halves
        ListNode1 first = head;
        while (second != null) {
            ListNode1 temp1 = first.next;
            ListNode1 temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }
    }

    // Helper: reverse linked list
    private static ListNode1 reverse(ListNode1 head) {
        ListNode1 prev = null;
        while (head != null) {
            ListNode1 next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    // Helper: print list
    public static void printList(ListNode1 head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // Example: 1 -> 2 -> 3 -> 4 -> 5
        ListNode1 head = new ListNode1(1);
        head.next = new ListNode1(2);
        head.next.next = new ListNode1(3);
        head.next.next.next = new ListNode1(4);
        head.next.next.next.next = new ListNode1(5);

        reorderList(head);

        // Expected: 1 -> 5 -> 2 -> 4 -> 3
        printList(head);
    }
}