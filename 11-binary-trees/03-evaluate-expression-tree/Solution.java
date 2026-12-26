import java.util.*;

public class Solution {
    // 0 = false, 1 = true, 2 = OR, 3 = AND
    public static boolean evaluateTree(TreeNode root) {
        // a leaf is already its own value
        if (root.left == null) {
            return root.val == 1;
        }
        // postorder: both children first, then the operator
        boolean left = evaluateTree(root.left);
        boolean right = evaluateTree(root.right);
        return root.val == 2 ? left || right : left && right;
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
        System.out.println(evaluateTree(build(2, 1, 3, null, null, 0, 1)));
        System.out.println(evaluateTree(build(0)));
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
