import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        // a single number is already sorted, so start at 1
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            int j = i - 1;
            // shift the bigger ones one slot to the right
            while (j >= 0 && nums[j] > current) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = current;  // drop it into the gap
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
