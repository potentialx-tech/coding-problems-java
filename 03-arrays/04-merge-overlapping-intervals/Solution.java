import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution {
    public static int[][] merge(int[][] intervals) {
        // sort by start
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> res = new ArrayList<>();
        int[] last = null;
        for (int[] current : intervals) {
            if (last != null && current[0] <= last[1]) {
                // they overlap: stretch the end
                last[1] = Math.max(last[1], current[1]);
            } else {
                // start a new block
                last = current;
                res.add(last);
            }
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(merge(intervals)));
    }
}
