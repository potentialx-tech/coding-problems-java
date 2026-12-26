import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public static boolean isValid(String s) {
        // stack of the closing symbols we expect
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            // opening: push the closing one we expect
            if (c == '(') stack.push(')');
            else if (c == '[') stack.push(']');
            else if (c == '{') stack.push('}');
            // closing: it has to be the one on top
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("{[()]}"));
        System.out.println(isValid("([)]"));
    }
}
