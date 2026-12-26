import java.util.*;

public class Solution {
    static int best;

    public static int maxSumBST(TreeNode root) {
        best = 0;
        visit(root);
        return best;
    }

    // returns {min, max, sum}
    static int[] visit(TreeNode node) {
        if (node == null) {
            return new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }
        int[] left = visit(node.left);
        int[] right = visit(node.right);
        if (left[1] < node.val && node.val < right[0]) {
            int sum = left[2] + right[2] + node.val;
            best = Math.max(best, sum);
            int min = Math.min(left[0], node.val);
            int max = Math.max(right[1], node.val);
            return new int[] {min, max, sum};
        }
        // not a BST: no ancestor can accept it
        return new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0};
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.build(1, 4, 3, 2, 4, 2, 5,
                null, null, null, null, null, null, 4, 6);
        System.out.println(maxSumBST(a));
        System.out.println(maxSumBST(TreeNode.build(4, 3, null, 1, 2)));
        System.out.println(maxSumBST(TreeNode.build(-4, -2, -5)));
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
