public class Solution {
    public static int reversePairs(int[] nums) {
        return count(nums, new int[nums.length], 0, nums.length - 1);
    }

    private static int count(int[] nums, int[] aux, int start, int end) {
        if (start >= end) return 0;
        int mid = (start + end) / 2;
        int total = count(nums, aux, start, mid) + count(nums, aux, mid + 1, end);

        // both halves are sorted now: count the crossing pairs
        int j = mid + 1;
        for (int i = start; i <= mid; i++) {
            // long, so twice an int cannot overflow
            while (j <= end && (long) nums[i] > 2L * nums[j]) j++;
            total += j - (mid + 1);
        }

        // regular merge sort merge
        for (int k = start; k <= end; k++) aux[k] = nums[k];
        int a = start, b = mid + 1;
        for (int k = start; k <= end; k++) {
            if (a > mid) nums[k] = aux[b++];
            else if (b > end) nums[k] = aux[a++];
            else if (aux[a] <= aux[b]) nums[k] = aux[a++];
            else nums[k] = aux[b++];
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(reversePairs(new int[]{1, 3, 2, 3, 1}));
        System.out.println(reversePairs(new int[]{2, 4, 3, 5, 1}));
    }
}
