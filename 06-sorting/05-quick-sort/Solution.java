import java.util.Arrays;
import java.util.Random;

public class Solution {
    private static final Random RANDOM = new Random();

    public static int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    private static void quickSort(int[] nums, int start, int end) {
        if (start >= end) return;  // one element or none: nothing to do
        // random pivot: no input order is always the worst case
        int pivot = nums[start + RANDOM.nextInt(end - start + 1)];
        int low = start, i = start, high = end;
        // smaller to the left, bigger to the right
        while (i <= high) {
            if (nums[i] < pivot) {
                swap(nums, low++, i++);
            } else if (nums[i] > pivot) {
                swap(nums, i, high--);
            } else {
                i++;
            }
        }
        // the ones equal to the pivot are already in place
        quickSort(nums, start, low - 1);
        quickSort(nums, high + 1, end);
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
