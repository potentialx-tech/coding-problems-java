import java.util.*;

public class Solution {
    static final int OFFSET = 10001;

    public static List<Integer> countSmaller(int[] nums) {
        int[] tree = new int[2 * OFFSET + 1];
        Integer[] result = new Integer[nums.length];
        // right to left: the tree only has what is to the right
        for (int i = nums.length - 1; i >= 0; i--) {
            int pos = nums[i] + OFFSET;
            result[i] = count(tree, pos - 1);
            add(tree, pos);
        }
        return Arrays.asList(result);
    }

    static int count(int[] tree, int pos) {
        int total = 0;
        for (; pos > 0; pos -= pos & -pos) {
            total += tree[pos];
        }
        return total;
    }

    static void add(int[] tree, int pos) {
        for (; pos < tree.length; pos += pos & -pos) {
            tree[pos]++;
        }
    }

    public static void main(String[] args) {
        System.out.println(countSmaller(new int[] {5, 2, 6, 1}));
        System.out.println(countSmaller(new int[] {-1}));
        System.out.println(countSmaller(new int[] {-1, -1}));
    }
}
