import java.util.*;

public class Solution {
    public static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = root;
        while (node != null) {
            // both on the same side: keep going down
            if (p.val < node.val && q.val < node.val) {
                node = node.left;
            } else if (p.val > node.val && q.val > node.val) {
                node = node.right;
            } else {
                // they split here: this is the ancestor
                return node;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode two = TreeNode.find(a, 2);
        TreeNode eight = TreeNode.find(a, 8), four = TreeNode.find(a, 4);
        System.out.println(lowestCommonAncestor(a, two, eight).val);
        System.out.println(lowestCommonAncestor(a, two, four).val);
        TreeNode b = TreeNode.build(2, 1);
        System.out.println(lowestCommonAncestor(b, b, b.left).val);
    }
}

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }

    // Builds the tree from its level order list; null is a gap.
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

    // Finds the node with that value in the search tree.
    static TreeNode find(TreeNode n, int v) {
        while (n != null && n.val != v) n = v < n.val ? n.left : n.right;
        return n;
    }
}
