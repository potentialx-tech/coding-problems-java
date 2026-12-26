import java.util.List;
import java.util.Stack;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        // pushed from bottom to top
        Stack<Integer> stack = new Stack<>();
        for (int x : new int[]{3, 1, 4, 2}) stack.push(x);
        assertEquals(List.of(1, 2, 3, 4), Solution.sortStack(stack));
    }

    @Test
    void example2() {
        Stack<Integer> stack = new Stack<>();
        for (int x : new int[]{41, 3, 32, 2, 11}) stack.push(x);
        assertEquals(List.of(2, 3, 11, 32, 41), Solution.sortStack(stack));
    }
}
