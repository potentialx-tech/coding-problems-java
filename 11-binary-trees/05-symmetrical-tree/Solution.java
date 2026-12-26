import java.util.*;

public class Solution {
    public static boolean isSymmetric(TreeNode root) {
        return mirror(root.left, root.right);
    }

    // preorder DFS, two at a time: check the pair, then go down
    static boolean mirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null || a.val != b.val) {
            return false;
        }
        // outer with outer, inner with inner
        return mirror(a.left, b.right) && mirror(a.right, b.left);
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
        System.out.println(isSymmetric(build(1, 2, 2, 3, 4, 4, 3)));
        System.out.println(isSymmetric(build(1, 2, 2, null, 3, null, 3)));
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
