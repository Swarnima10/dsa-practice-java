
public class ReverseLinkedList {
	public static ListNode reverse(ListNode head) {
		if(head == null) {
			return null;
		}
		if(head.next == null) {
			return head;
		}
		ListNode prevNode = null;
		ListNode currNode = head;
		while(currNode!=null) {
			ListNode nextNode = currNode.next;
			currNode.next = prevNode;
			prevNode = currNode;
			currNode= nextNode;
			
		}
		head = prevNode;
		return head;
	}
	
	public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);

        head = reverse(head);

        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }

}
