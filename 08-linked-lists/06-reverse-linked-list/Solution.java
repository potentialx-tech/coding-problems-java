public class Solution {
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next; // save the rest
            curr.next = prev;          // flip the arrow
            prev = curr;               // move prev forward
            curr = next;               // move curr forward
        }
        return prev; // the new head
    }

    static void printList(ListNode head) {
        StringBuilder sb = new StringBuilder();
        for (ListNode n = head; n != null; n = n.next) {
            sb.append(n.val);
            if (n.next != null) sb.append(" -> ");
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        ListNode n = head;
        for (int v = 2; v <= 5; v++) {
            n.next = new ListNode(v);
            n = n.next;
        }
        printList(head);
        printList(reverseList(head));
    }

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
}
