public class Solution {
    public static int maxDepth(TreeNode root) {
        // empty tree: zero levels
        if (root == null) {
            return 0;
        }
        // ask each child
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        // this node adds one level
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        // 1 -> 2 -> 4 -> 5 is the longest branch
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.left.right = new TreeNode(5);
        System.out.println("Levels: " + maxDepth(root));
    }
}
