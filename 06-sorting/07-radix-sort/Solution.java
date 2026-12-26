public class Solution {
    public static int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int max = 0;
        for (int x : nums) max = Math.max(max, x);

        // radix sort: ones, tens, hundreds...
        int[] aux = new int[n];
        for (long exp = 1; max / exp > 0; exp *= 10) {
            int[] count = new int[10];
            for (int x : nums) count[(int) (x / exp % 10)]++;
            // count[d] = where the zone of digit d ends
            for (int d = 1; d < 10; d++) count[d] += count[d - 1];
            // back to front so it stays stable
            for (int i = n - 1; i >= 0; i--) {
                int d = (int) (nums[i] / exp % 10);
                aux[--count[d]] = nums[i];
            }
            int[] tmp = nums; nums = aux; aux = tmp;
        }

        int best = 0;
        for (int i = 1; i < n; i++) {
            best = Math.max(best, nums[i] - nums[i - 1]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maximumGap(new int[]{3, 6, 9, 1}));
        System.out.println(maximumGap(new int[]{10}));
    }
}
