import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // indexes with increasing heights, bottom to top
        Deque<Integer> stack = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= n; i++) {
            // height zero at the end empties the stack
            int current = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] >= current) {
                int h = heights[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                int width = i - left - 1;
                best = Math.max(best, h * width);
            }
            stack.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] a = {2, 1, 5, 6, 2, 3};
        int[] b = {2, 4};
        System.out.println(largestRectangleArea(a));
        System.out.println(largestRectangleArea(b));
    }
}
