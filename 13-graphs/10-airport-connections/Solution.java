import java.util.*;

public class Solution {
    public List<Integer> findSmallestSetOfVertices(
            int n, List<List<Integer>> edges) {
        boolean[] hasIncoming = new boolean[n];
        for (List<Integer> e : edges) {
            hasIncoming[e.get(1)] = true;   // someone reaches it
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!hasIncoming[i]) result.add(i);   // nothing comes in
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        var one = edgeList(0, 1, 0, 2, 2, 5, 3, 4, 4, 2);
        var two = edgeList(0, 1, 2, 1, 3, 1, 1, 4, 2, 4);
        System.out.println(s.findSmallestSetOfVertices(6, one));
        System.out.println(s.findSmallestSetOfVertices(5, two));
    }

    // Builds the edge list from pairs of numbers.
    static List<List<Integer>> edgeList(int... v) {
        List<List<Integer>> r = new ArrayList<>();
        for (int i = 0; i < v.length; i += 2)
            r.add(List.of(v[i], v[i + 1]));
        return r;
    }
}
