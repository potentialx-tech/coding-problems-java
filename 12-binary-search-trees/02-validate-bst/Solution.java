public class Solution {
    public static boolean isValidBST(TreeNode root) {
        // long: MIN_VALUE fits in the range too
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    // every node must sit strictly between min and max
    private static boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        // left: this node becomes the new max
        if (!validate(node.left, min, node.val)) return false;
        // right: this node becomes the new min
        return validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.right = new TreeNode(4);
        System.out.println(isValidBST(root));
        // now the 6 from the drawing
        root.left.right = new TreeNode(6);
        System.out.println(isValidBST(root));
    }
}
