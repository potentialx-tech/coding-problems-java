import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public static String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            // double slashes give empty pieces
            if (part.isEmpty() || part.equals(".")) {
                continue;               // nothing changes
            } else if (part.equals("..")) {
                if (!stack.isEmpty()) stack.pop();  // go up one level
            } else {
                stack.push(part);
            }
        }
        StringBuilder sb = new StringBuilder();
        // the stack is reversed: the bottom is the first folder
        while (!stack.isEmpty()) {
            sb.append("/").append(stack.pollLast());
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }

    public static void main(String[] args) {
        for (String p : new String[]{"/home//foo/",
                "/home/user/Documents/../Pictures", "/../"})
            System.out.println(simplifyPath(p));
    }
}
