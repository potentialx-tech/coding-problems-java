import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    static List<Integer> values(ListNode h) {
        List<Integer> out = new ArrayList<>();
        for (; h != null; h = h.next) out.add(h.val);
        return out;
    }

    @Test
    void example1() {
        var res = Solution.addTwoNumbers(Solution.build(2, 4, 3),
                Solution.build(5, 6, 4));
        assertEquals(List.of(7, 0, 8), values(res));
    }

    @Test
    void example2() {
        var res = Solution.addTwoNumbers(Solution.build(0),
                Solution.build(0));
        assertEquals(List.of(0), values(res));
    }

    @Test
    void example3() {
        var res = Solution.addTwoNumbers(
                Solution.build(9, 9, 9, 9, 9, 9, 9),
                Solution.build(9, 9, 9, 9));
        assertEquals(List.of(8, 9, 9, 9, 0, 0, 0, 1), values(res));
    }
}
