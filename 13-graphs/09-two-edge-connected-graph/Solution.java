import java.util.*;

public class Solution {
    private List<List<Integer>> graph = new ArrayList<>();
    private List<List<Integer>> bridges = new ArrayList<>();
    private int[] disc, low;
    private int time = 0;

    public List<List<Integer>> criticalConnections(
            int n, List<List<Integer>> connections) {
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        // undirected: add both directions
        for (List<Integer> e : connections) {
            graph.get(e.get(0)).add(e.get(1));
            graph.get(e.get(1)).add(e.get(0));
        }
        disc = new int[n];
        low = new int[n];
        dfs(0, -1);
        return bridges;
    }

    private void dfs(int u, int parent) {
        disc[u] = low[u] = ++time;
        for (int v : graph.get(u)) {
            if (v == parent) continue;
            if (disc[v] == 0) {
                dfs(v, u);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) bridges.add(List.of(u, v));
            } else {
                // back edge to an ancestor
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    public static void main(String[] args) {
        var one = edges(0, 1, 1, 2, 2, 0, 1, 3);
        var two = edges(0, 1);
        System.out.println(new Solution().criticalConnections(4, one));
        System.out.println(new Solution().criticalConnections(2, two));
    }

    // Builds the edge list from pairs of numbers.
    static List<List<Integer>> edges(int... v) {
        List<List<Integer>> r = new ArrayList<>();
        for (int i = 0; i < v.length; i += 2)
            r.add(List.of(v[i], v[i + 1]));
        return r;
    }
}
