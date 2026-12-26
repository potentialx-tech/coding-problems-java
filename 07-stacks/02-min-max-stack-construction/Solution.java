import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    static class MinStack {
        // each entry stores {value, min so far}
        private final Deque<int[]> stack = new ArrayDeque<>();

        public void push(int val) {
            // empty stack: the value is its own min
            int min = stack.isEmpty() ? val
                    : Math.min(val, stack.peek()[1]);
            stack.push(new int[]{val, min});
        }

        public void pop() {
            stack.pop();
        }

        public int top() {
            return stack.peek()[0];
        }

        public int getMin() {
            return stack.peek()[1];
        }
    }

    public static void main(String[] args) {
        MinStack s = new MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println(s.getMin());
        s.pop();
        // expected: -3, 0, -2
        System.out.println(s.top());
        System.out.println(s.getMin());
    }
}
