import java.util.*;

public class Solution {
    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        dfs(root, "", paths);
        return paths;
    }

    // DFS in preorder: the node first, then its children
    static void dfs(TreeNode node, String path, List<String> paths) {
        if (node == null) {
            return;
        }
        String current = path + node.val;
        // a leaf closes a complete path
        if (node.left == null && node.right == null) {
            paths.add(current);
            return;
        }
        // each branch gets its own copy of the string
        dfs(node.left, current + "->", paths);
        dfs(node.right, current + "->", paths);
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
        System.out.println(binaryTreePaths(build(1, 2, 3, null, 5)));
        System.out.println(binaryTreePaths(build(1)));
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
