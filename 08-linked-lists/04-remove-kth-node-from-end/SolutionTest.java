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
        var res = Solution.removeNthFromEnd(
                Solution.list(1, 2, 3, 4, 5), 2);
        assertEquals(List.of(1, 2, 3, 5), values(res));
    }

    @Test
    void example2() {
        var res = Solution.removeNthFromEnd(Solution.list(1), 1);
        assertEquals(List.of(), values(res));
    }

    @Test
    void example3() {
        var res = Solution.removeNthFromEnd(Solution.list(1, 2), 1);
        assertEquals(List.of(1), values(res));
    }
}
