import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        var res = Solution.connect(Solution.build(1, 2, 3, 4, 5, 6, 7));
        assertEquals("[1,#,2,3,#,4,5,6,7,#]", Solution.byNext(res));
    }

    @Test
    void example2() {
        var res = Solution.connect(Solution.build());
        assertEquals("[]", Solution.byNext(res));
    }
}
