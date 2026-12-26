class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head); // dummy before the head
        ListNode ahead = dummy, behind = dummy;
        for (int i = 0; i < n; i++) ahead = ahead.next;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        behind.next = behind.next.next; // skip the extra node
        return dummy.next;
    }

    static ListNode list(int... v) {
        ListNode h = null;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static void printList(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next)
            sb.append(n.val).append(n.next != null ? ", " : "");
        System.out.println(sb.append("]"));
    }

    public static void main(String[] args) {
        printList(removeNthFromEnd(list(1, 2, 3, 4, 5), 2));
        printList(removeNthFromEnd(list(1), 1));
        printList(removeNthFromEnd(list(1, 2), 1));
    }
}
