import java.util.*;

public class Solution {
    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (true) {
            // go all the way left, stacking the path
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            k--;
            if (k == 0) {
                return node.val;
            }
            // next in order: the smallest on the right side
            node = node.right;
        }
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.build(3, 1, 4, null, 2);
        System.out.println(kthSmallest(a, 1));
        TreeNode b = TreeNode.build(5, 3, 6, 2, 4, null, null, 1);
        System.out.println(kthSmallest(b, 3));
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
}
