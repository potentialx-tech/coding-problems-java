import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    // the answer can come in any order: compare them sorted
    private static String sorted(List<List<Integer>> r) {
        List<String> out = new ArrayList<>();
        for (List<Integer> p : r) {
            StringBuilder sb = new StringBuilder();
            for (int x : p) sb.append(x);
            out.add(sb.toString());
        }
        Collections.sort(out);
        return String.join(" ", out);
    }

    @Test
    void example1() {
        List<List<Integer>> r = s.permute(new int[]{1, 2, 3});
        assertEquals("123 132 213 231 312 321", sorted(r));
    }

    @Test
    void example2() {
        List<List<Integer>> r = s.permute(new int[]{0, 1});
        assertEquals("01 10", sorted(r));
    }

    @Test
    void example3() {
        List<List<Integer>> r = s.permute(new int[]{1});
        assertEquals("1", sorted(r));
    }
}
