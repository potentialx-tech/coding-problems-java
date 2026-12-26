import java.util.*;

public class Solution {
    public static int closestValue(TreeNode root, double target) {
        int closest = root.val;
        TreeNode node = root;

        while (node != null) {
            double dist = Math.abs(node.val - target);
            double best = Math.abs(closest - target);
            // on a tie, keep the smaller value
            if (dist < best || (dist == best && node.val < closest)) {
                closest = node.val;
            }
            // BST property: only one side can be closer
            node = target < node.val ? node.left : node.right;
        }
        return closest;
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.build(4, 2, 5, 1, 3);
        System.out.println(closestValue(a, 3.714286));
        System.out.println(closestValue(TreeNode.build(1), 4.428571));
        System.out.println(closestValue(a, 3.5));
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
