import java.util.*;

public class Solution {
    static TreeNode first, second, prev;

    public static void recoverTree(TreeNode root) {
        first = second = prev = null;
        inorder(root);
        // swap the two culprits back
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    static void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        // a drop: prev is bigger than this node
        if (prev != null && prev.val > node.val) {
            if (first == null) {
                first = prev;
            }
            second = node;
        }
        prev = node;
        inorder(node.right);
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.build(1, 3, null, null, 2);
        recoverTree(a);
        System.out.println(TreeNode.serialize(a));
        TreeNode b = TreeNode.build(3, 1, 4, null, null, 2);
        recoverTree(b);
        System.out.println(TreeNode.serialize(b));
    }
}

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }

    // Builds the tree from its level-order list; null is a gap.
    static TreeNode build(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode root = new TreeNode(v[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        for (int i = 1; i < v.length; i += 2) {
            TreeNode n = queue.poll();
            if (v[i] != null) queue.add(n.left = new TreeNode(v[i]));
            if (i + 1 < v.length && v[i + 1] != null)
                queue.add(n.right = new TreeNode(v[i + 1]));
        }
        return root;
    }

    // Writes it level by level, same as in the statement.
    static String serialize(TreeNode root) {
        List<String> p = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            p.add(n == null ? "null" : String.valueOf(n.val));
            if (n != null) { queue.add(n.left); queue.add(n.right); }
        }
        while (!p.isEmpty() && p.get(p.size() - 1).equals("null"))
            p.remove(p.size() - 1);
        return "[" + String.join(",", p) + "]";
    }
}
