import java.util.*;

public class Solution {
    static int best;

    public static int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }

    // postorder: the most this node can offer its parent
    static int gain(TreeNode node) {
        if (node == null) {
            return 0;
        }
        // a negative branch only hurts: drop it
        int left = Math.max(0, gain(node.left));
        int right = Math.max(0, gain(node.right));
        // the path that turns at this node
        best = Math.max(best, node.val + left + right);
        return node.val + Math.max(left, right);
    }

    // Builds the tree from its level-order list; null is a gap.
    static TreeNode build(Integer... values) {
        if (values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (i < values.length) {
            TreeNode node = queue.poll();
            if (values[i] != null) {
                node.left = new TreeNode(values[i]);
                queue.add(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new TreeNode(values[i]);
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        System.out.println(maxPathSum(build(1, 2, 3)));
        TreeNode b = build(-10, 9, 20, null, null, 15, 7);
        System.out.println(maxPathSum(b));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
