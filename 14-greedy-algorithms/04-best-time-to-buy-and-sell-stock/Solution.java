public class Solution {
    public static int maxProfit(int[] prices) {
        // the cheapest price seen so far
        int minPrice = Integer.MAX_VALUE;
        // the best profit found
        int best = 0;
        for (int price : prices) {
            // is today the cheapest day?
            minPrice = Math.min(minPrice, price);
            // how much if I sell today?
            best = Math.max(best, price - minPrice);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] prices = {8, 3, 6, 2, 9, 5};
        System.out.println(maxProfit(prices));
        // prices that only go down
        int[] falling = {9, 7, 4, 1};
        System.out.println(maxProfit(falling));
    }
}
