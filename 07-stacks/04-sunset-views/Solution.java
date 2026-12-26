import java.util.Arrays;

public class Solution {
    public static int[] findBuildings(int[] heights) {
        // stack of indices, heights strictly decreasing
        int[] stack = new int[heights.length];
        int top = 0;
        for (int i = 0; i < heights.length; i++) {
            // this one blocks the view of any building that is not taller
            while (top > 0 && heights[stack[top - 1]] <= heights[i]) {
                top--;
            }
            stack[top++] = i;
        }
        // the stack is already the answer, in order
        return Arrays.copyOf(stack, top);
    }

    public static void main(String[] args) {
        int[][] cases = {{4, 2, 3, 1}, {4, 3, 2, 1}, {1, 3, 2, 4}};
        for (int[] h : cases)
            System.out.println(Arrays.toString(findBuildings(h)));
    }
}
