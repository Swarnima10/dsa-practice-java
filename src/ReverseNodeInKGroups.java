public class ReverseNodeInKGroups {

    public static ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || k == 1) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prevGroup = dummy;

        while (true) {

            // Find the kth node
            ListNode kthNode = prevGroup;
            for (int i = 0; i < k && kthNode != null; i++) {
                kthNode = kthNode.next;
            }

            // Less than k nodes remaining
            if (kthNode == null) {
                break;
            }

            ListNode nextGroup = kthNode.next;

            // Reverse current k-group
            ListNode prevNode = nextGroup;
            ListNode currNode = prevGroup.next;

            while (currNode != nextGroup) {
                ListNode nextNode = currNode.next;

                currNode.next = prevNode;
                prevNode = currNode;
                currNode = nextNode;
            }

            // Connect the reversed group
            ListNode temp = prevGroup.next;
            prevGroup.next = kthNode;
            prevGroup = temp;
        }

        return dummy.next;
    }
}