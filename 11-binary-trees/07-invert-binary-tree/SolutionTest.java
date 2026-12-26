import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        var res = Solution.invertTree(Solution.build(4, 2, 7, 1, 3, 6, 9));
        assertEquals("[4,7,2,9,6,3,1]", Solution.toText(res));
    }

    @Test
    void example2() {
        var res = Solution.invertTree(Solution.build(2, 1, 3));
        assertEquals("[2,3,1]", Solution.toText(res));
    }

    @Test
    void example3() {
        var res = Solution.invertTree(Solution.build());
        assertEquals("[]", Solution.toText(res));
    }
}
