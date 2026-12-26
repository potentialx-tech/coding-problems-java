import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Solution {
    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        Arrays.fill(answer, -1);
        // indexes still waiting for their next greater number
        Deque<Integer> stack = new ArrayDeque<>();
        for (int k = 0; k < 2 * n; k++) {
            int i = k % n;  // two laps to simulate the circle
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                answer[stack.pop()] = nums[i];
            }
            if (k < n) stack.push(i);
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 1};
        int[] b = {1, 2, 3, 4, 3};
        System.out.println(Arrays.toString(nextGreaterElements(a)));
        System.out.println(Arrays.toString(nextGreaterElements(b)));
    }
}
