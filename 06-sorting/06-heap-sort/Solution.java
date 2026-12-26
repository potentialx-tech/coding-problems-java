import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int n = nums.length;
        // 1. build a max-heap, from the bottom up
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(nums, i, n);
        }
        // 2. send the max to the end and repair the heap that is left
        for (int end = n - 1; end > 0; end--) {
            swap(nums, 0, end);
            siftDown(nums, 0, end);
        }
        return nums;
    }

    private static void siftDown(int[] nums, int i, int size) {
        while (true) {
            int largest = i;
            int left = 2 * i + 1, right = 2 * i + 2;
            // pick the larger child, if there is one
            if (left < size && nums[left] > nums[largest]) largest = left;
            if (right < size && nums[right] > nums[largest]) largest = right;
            if (largest == i) return;
            swap(nums, i, largest);
            i = largest;
        }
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
