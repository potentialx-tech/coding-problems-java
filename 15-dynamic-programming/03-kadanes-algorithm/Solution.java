public class Solution {
    public static int maxSubArray(int[] nums) {
        // best sum ending here, and best overall
        int current = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            // keep going, or start over here?
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums));
    }
}
