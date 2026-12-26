import java.util.*;

public class Solution {
    public static TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    static TreeNode build(int[] nums, int start, int end) {
        // empty range: nothing to build
        if (start > end) {
            return null;
        }
        int mid = (start + end) / 2;
        // preorder: the node first, then its children
        TreeNode node = new TreeNode(nums[mid]);
        node.left = build(nums, start, mid - 1);
        node.right = build(nums, mid + 1, end);
        return node;
    }

    public static void main(String[] args) {
        int[] a = {-10, -3, 0, 5, 9};
        System.out.println(TreeNode.serialize(sortedArrayToBST(a)));
        int[] b = {1, 3};
        System.out.println(TreeNode.serialize(sortedArrayToBST(b)));
    }
}

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }

    // Writes the tree level by level, same as in the statement.
    static String serialize(TreeNode root) {
        List<String> parts = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            parts.add(n == null ? "null" : String.valueOf(n.val));
            if (n != null) { queue.add(n.left); queue.add(n.right); }
        }
        while (!parts.isEmpty() && parts.get(parts.size() - 1).equals("null"))
            parts.remove(parts.size() - 1);
        return "[" + String.join(",", parts) + "]";
    }
}
