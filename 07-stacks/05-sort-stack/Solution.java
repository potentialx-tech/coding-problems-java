import java.util.Stack;

public class Solution {
    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) return stack;
        int top = stack.pop();
        sortStack(stack);         // sort what is left
        insert(stack, top);       // then put the top in its place
        return stack;
    }

    private static void insert(Stack<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }
        // hold the larger one while we recurse
        int larger = stack.pop();
        insert(stack, value);
        stack.push(larger);
    }

    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        for (int x : new int[]{3, 1, 4, 2}) a.push(x);
        System.out.println(sortStack(a));  // prints bottom to top
        Stack<Integer> b = new Stack<>();
        for (int x : new int[]{41, 3, 32, 2, 11}) b.push(x);
        System.out.println(sortStack(b));
    }
}
