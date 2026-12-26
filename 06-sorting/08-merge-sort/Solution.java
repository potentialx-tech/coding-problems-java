import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int[] aux = new int[nums.length];
        mergeSort(nums, aux, 0, nums.length - 1);
        return nums;
    }

    private static void mergeSort(int[] nums, int[] aux, int lo, int hi) {
        if (lo >= hi) return;  // one element or none
        int mid = (lo + hi) / 2;
        mergeSort(nums, aux, lo, mid);
        mergeSort(nums, aux, mid + 1, hi);
        merge(nums, aux, lo, mid, hi);
    }

    private static void merge(int[] nums, int[] aux, int lo, int mid, int hi) {
        // copy the range, then fill nums back in order
        for (int k = lo; k <= hi; k++) aux[k] = nums[k];
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) nums[k] = aux[j++];
            else if (j > hi) nums[k] = aux[i++];
            else if (aux[i] <= aux[j]) nums[k] = aux[i++];  // <= keeps it stable
            else nums[k] = aux[j++];
        }
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
