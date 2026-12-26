import java.util.*;

public class Solution {
    // the next node in inorder, using the parent pointer
    public static TreeNode inorderSuccessor(TreeNode node) {
        // case 1: there is a right child; go to its leftmost node
        if (node.right != null) {
            TreeNode current = node.right;
            while (current.left != null) {
                current = current.left;
            }
            return current;
        }
        // case 2: climb while we come up from the right
        TreeNode current = node;
        while (current.parent != null && current.parent.right == current) {
            current = current.parent;
        }
        return current.parent;
    }

    static String value(TreeNode node) {
        return node == null ? "null" : String.valueOf(node.val);
    }

    // Builds the tree level by level and gives each node its parent.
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
                node.left.parent = node;
                queue.add(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new TreeNode(values[i]);
                node.right.parent = node;
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    // Finds the node with that value (no repeats in the examples).
    static TreeNode find(TreeNode node, int value) {
        if (node == null || node.val == value) {
            return node;
        }
        TreeNode left = find(node.left, value);
        return left != null ? left : find(node.right, value);
    }

    public static void main(String[] args) {
        TreeNode a = build(2, 1, 3);
        System.out.println(value(inorderSuccessor(find(a, 1))));
        TreeNode b = build(5, 3, 6, 2, 4, null, null, 1);
        System.out.println(value(inorderSuccessor(find(b, 6))));
        System.out.println(value(inorderSuccessor(find(b, 4))));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode parent;

    TreeNode(int val) {
        this.val = val;
    }
}
