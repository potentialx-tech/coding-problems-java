import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int n = nums.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            // after each pass, the biggest one left is already in place
            for (int i = 0; i < n - 1 - pass; i++) {
                if (nums[i] > nums[i + 1]) {
                    // swap the two neighbors
                    int tmp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break;  // no swaps: already sorted
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
