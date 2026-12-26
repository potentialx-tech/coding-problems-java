import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void example1() {
        assertEquals("/home/foo", Solution.simplifyPath("/home//foo/"));
    }

    @Test
    void example2() {
        assertEquals("/home/user/Pictures",
                Solution.simplifyPath("/home/user/Documents/../Pictures"));
    }

    @Test
    void example3() {
        assertEquals("/", Solution.simplifyPath("/../"));
    }
}
