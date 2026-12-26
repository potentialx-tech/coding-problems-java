import java.util.Arrays;

public class Solution {
    public long minimumWaitingTime(int[] queries) {
        Arrays.sort(queries);              // shortest first
        int n = queries.length;
        long total = 0;
        for (int i = 0; i < n; i++) {
            int remaining = n - 1 - i;     // how many wait on it
            total += (long) queries[i] * remaining;
        }
        return total;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minimumWaitingTime(new int[]{5, 1, 3}));
        System.out.println(s.minimumWaitingTime(new int[]{2, 2, 7, 1}));
        System.out.println(s.minimumWaitingTime(new int[]{4}));
    }
}
