import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SolutionTest {
    // compare ignoring the order of the triplets
    static Set<List<Integer>> toSet(List<List<Integer>> triplets) {
        return new HashSet<>(triplets);
    }

    @Test
    void example1() {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        Set<List<Integer>> exp = Set.of(
            List.of(-1, -1, 2), List.of(-1, 0, 1));
        assertEquals(exp, toSet(Solution.threeSum(nums)));
    }

    @Test
    void example2() {
        int[] nums = {0, 1, 1};
        assertEquals(Set.of(), toSet(Solution.threeSum(nums)));
    }

    @Test
    void example3() {
        int[] nums = {0, 0, 0};
        Set<List<Integer>> exp = Set.of(List.of(0, 0, 0));
        assertEquals(exp, toSet(Solution.threeSum(nums)));
    }
}
