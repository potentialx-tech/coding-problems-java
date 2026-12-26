public class Solution {
    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int twoBack = 1;  // step 1
        int oneBack = 2;  // step 2
        for (int i = 3; i <= n; i++) {
            int current = oneBack + twoBack;
            // slide the window up one step
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(5));
        System.out.println(climbStairs(45));
    }
}
