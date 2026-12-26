import java.util.*;

public class Solution {
    private Map<TreeNode, TreeNode> parent;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        parent = new HashMap<>();   // DFS: the parent of each node
        markParents(root, null);

        // BFS: one level per step of distance
        Queue<TreeNode> queue = new ArrayDeque<>();
        Set<TreeNode> seen = new HashSet<>();
        queue.add(target);
        seen.add(target);
        for (int d = 0; d < k && !queue.isEmpty(); d++) {
            // one full level per round
            for (int n = queue.size(); n > 0; n--) {
                TreeNode node = queue.poll();
                TreeNode[] three = {node.left, node.right, parent.get(node)};
                for (TreeNode neighbor : three) {
                    // skip nulls and nodes we already saw
                    if (neighbor != null && seen.add(neighbor)) {
                        queue.add(neighbor);
                    }
                }
            }
        }
        List<Integer> result = new ArrayList<>();
        for (TreeNode node : queue) result.add(node.val);
        return result;
    }

    void markParents(TreeNode node, TreeNode from) {
        if (node == null) return;
        parent.put(node, from);
        markParents(node.left, node);
        markParents(node.right, node);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode a = TreeNode.build(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        System.out.println(s.distanceK(a, TreeNode.find(a, 5), 2));
        TreeNode b = TreeNode.build(1);
        System.out.println(s.distanceK(b, TreeNode.find(b, 1), 3));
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
            TreeNode node = queue.poll();
            if (v[i] != null) queue.add(node.left = new TreeNode(v[i]));
            if (i + 1 < v.length && v[i + 1] != null)
                queue.add(node.right = new TreeNode(v[i + 1]));
        }
        return root;
    }

    // Finds the node with that value (no repeats in the examples).
    static TreeNode find(TreeNode n, int value) {
        if (n == null || n.val == value) return n;
        TreeNode left = find(n.left, value);
        return left != null ? left : find(n.right, value);
    }
}
