import java.util.Arrays;

public class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        // the last one sits right before the boundary of target + 1
        int last = lowerBound(nums, target + 1) - 1;
        return new int[]{first, last};
    }

    private int lowerBound(int[] nums, int value) {
        // right is exclusive: the answer can land past the end
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {5, 7, 7, 8, 8, 10};
        System.out.println(Arrays.toString(s.searchRange(nums, 8)));
        System.out.println(Arrays.toString(s.searchRange(nums, 6)));
        int[] empty = {};
        System.out.println(Arrays.toString(s.searchRange(empty, 0)));
    }
}
