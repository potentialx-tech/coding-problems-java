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
        var res = Solution.deleteDuplicates(Solution.build(1, 1, 2));
        assertEquals(List.of(1, 2), values(res));
    }

    @Test
    void example2() {
        var res = Solution.deleteDuplicates(Solution.build(1, 1, 2, 3, 3));
        assertEquals(List.of(1, 2, 3), values(res));
    }
}
