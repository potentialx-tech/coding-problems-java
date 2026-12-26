import java.util.*;

public class Solution {
    // preorder DFS: flip this node, then its children
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        // swap the two children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

    // Builds the tree from its level order list; null is a gap.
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

    // Writes the tree level by level, just like in the statement.
    static String toText(TreeNode root) {
        List<String> parts = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                parts.add("null");
                continue;
            }
            parts.add(String.valueOf(node.val));
            queue.add(node.left);
            queue.add(node.right);
        }
        while (!parts.isEmpty() && parts.getLast().equals("null")) {
            parts.removeLast();
        }
        return "[" + String.join(",", parts) + "]";
    }

    public static void main(String[] args) {
        System.out.println(toText(invertTree(build(4, 2, 7, 1, 3, 6, 9))));
        System.out.println(toText(invertTree(build(2, 1, 3))));
        System.out.println(toText(invertTree(build())));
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
