import java.util.*;

public class Solution {
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    // left, node, right
    static void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }

    // the node goes before its children
    static void preorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        result.add(node.val);
        preorder(node.left, result);
        preorder(node.right, result);
    }

    static void postorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.val);
    }

    public static void main(String[] args) {
        System.out.println(inorderTraversal(TreeNode.build(1, null, 2, 3)));
        System.out.println(inorderTraversal(TreeNode.build()));
        TreeNode bst = TreeNode.build(4, 2, 6, 1, 3, 5, 7);
        System.out.println(inorderTraversal(bst));
        List<Integer> pre = new ArrayList<>(), post = new ArrayList<>();
        preorder(bst, pre);
        postorder(bst, post);
        System.out.println(pre + " " + post);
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
