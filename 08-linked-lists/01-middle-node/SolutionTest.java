import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    static ListNode list(int... v) {
        ListNode h = null;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static List<Integer> values(ListNode h) {
        List<Integer> out = new ArrayList<>();
        for (; h != null; h = h.next) out.add(h.val);
        return out;
    }

    @Test
    void example1() {
        var res = Solution.middleNode(list(1, 2, 3, 4, 5));
        assertEquals(List.of(3, 4, 5), values(res));
    }

    @Test
    void example2() {
        var res = Solution.middleNode(list(1, 2, 3, 4, 5, 6));
        assertEquals(List.of(4, 5, 6), values(res));
    }
}
