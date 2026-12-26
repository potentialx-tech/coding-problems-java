import java.util.*;

public class Solution {
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        // BST order: the key can only be on one side
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            // zero or one child: the child takes its place
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            TreeNode successor = root.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            root.val = successor.val;
            root.right = deleteNode(root.right, successor.val);
        }
        return root;
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.build(5, 3, 6, 2, 4, null, 7);
        System.out.println(TreeNode.text(deleteNode(a, 3)));
        TreeNode b = TreeNode.build(5, 3, 6, 2, 4, null, 7);
        System.out.println(TreeNode.text(deleteNode(b, 0)));
        System.out.println(TreeNode.text(deleteNode(TreeNode.build(), 0)));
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

    // Writes it back level by level, just like in the statement.
    static String text(TreeNode root) {
        List<String> out = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            out.add(n == null ? "null" : String.valueOf(n.val));
            if (n != null) { queue.add(n.left); queue.add(n.right); }
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null"))
            out.remove(out.size() - 1);
        return "[" + String.join(",", out) + "]";
    }
}
