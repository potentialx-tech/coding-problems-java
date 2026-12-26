import java.util.*;

public class Solution {
    // level-order BFS with no queue: the level above is linked by next
    public static TreeNode connect(TreeNode root) {
        TreeNode start = root;
        while (start != null && start.left != null) {
            TreeNode node = start;
            while (node != null) {
                // siblings: same parent
                node.left.next = node.right;
                // cousins: this right child to the next left child
                if (node.next != null) {
                    node.right.next = node.next.left;
                }
                node = node.next;
            }
            // level linked: descend to its leftmost node
            start = start.left;
        }
        return root;
    }

    // Walks each level following next and closes the level with #
    static String byNext(TreeNode root) {
        List<String> parts = new ArrayList<>();
        for (TreeNode row = root; row != null; row = row.left) {
            for (TreeNode node = row; node != null; node = node.next) {
                parts.add(String.valueOf(node.val));
            }
            parts.add("#");
        }
        return "[" + String.join(",", parts) + "]";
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
        System.out.println(byNext(connect(build(1, 2, 3, 4, 5, 6, 7))));
        System.out.println(byNext(connect(build())));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode next;

    TreeNode(int val) {
        this.val = val;
    }
}
