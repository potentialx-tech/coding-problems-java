class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    public static ListNode deleteDuplicates(ListNode head) {
        // the first node of each group always stays
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.next.val == current.val) {
                current.next = current.next.next; // skip the duplicate
            } else {
                current = current.next;
            }
        }
        return head;
    }

    static ListNode build(int... v) {
        ListNode h = null;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static void print(ListNode n) {
        StringBuilder sb = new StringBuilder();
        for (; n != null; n = n.next)
            sb.append(n.val).append(n.next != null ? ", " : "");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        print(deleteDuplicates(build(1, 1, 2)));
        print(deleteDuplicates(build(1, 1, 2, 3, 3)));
    }
}
