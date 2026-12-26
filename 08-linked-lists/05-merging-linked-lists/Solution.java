class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) { // same node, not same value
            // at the end of a list, jump to the other head
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }

    static ListNode build(ListNode tail, int... v) {
        ListNode h = tail;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static void print(ListNode n) {
        System.out.println(n == null ? "No intersection"
                : "Intersection at the node with value " + n.val);
    }

    public static void main(String[] args) {
        ListNode s1 = build(null, 8, 4, 5);
        print(getIntersectionNode(build(s1, 4, 1), build(s1, 5, 6, 1)));
        ListNode s2 = build(null, 2, 4);
        print(getIntersectionNode(build(s2, 1, 9, 1), build(s2, 3)));
        ListNode x = build(null, 2, 6, 4), y = build(null, 1, 5);
        print(getIntersectionNode(x, y));
    }
}
