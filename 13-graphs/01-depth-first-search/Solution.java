import java.util.*;

public class Solution {
    static class Node {
        int val;
        List<Node> children = new ArrayList<>();
        Node(int val) { this.val = val; }
    }

    public List<Integer> preorder(Node root) {
        List<Integer> result = new ArrayList<>();
        dfs(root, result);
        return result;
    }

    private void dfs(Node node, List<Integer> result) {
        if (node == null) return;      // base case: empty tree
        result.add(node.val);          // preorder: the node first
        for (Node child : node.children) {
            dfs(child, result);        // then each child, in order
        }
    }

    // builds the tree level by level; each group of children ends in null
    static Node build(Integer[] data) {
        if (data.length == 0 || data[0] == null) return null;
        Node root = new Node(data[0]);
        Deque<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 2;
        while (!queue.isEmpty() && i < data.length) {
            Node parent = queue.poll();
            while (i < data.length && data[i] != null) {
                Node child = new Node(data[i++]);
                parent.children.add(child);
                queue.add(child);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Integer[] one = {1, null, 3, 2, 4, null, 5, 6};
        Integer[] two = {1, null, 2, 3, 4, 5, null, null,
                6, 7, null, 8, null, 9, 10, null, null,
                11, null, 12, null, 13, null, null, 14};
        System.out.println(s.preorder(build(one)));
        System.out.println(s.preorder(build(two)));
    }
}
