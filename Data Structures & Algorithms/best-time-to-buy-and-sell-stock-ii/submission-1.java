class Solution {
    public int maxProfit(int[] prices) {
        int bought = 1, stock = prices[0], profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (bought == 1 && prices[i] > stock) {
                profit += prices[i] - stock;
            }
            stock = prices[i];
        }
        return profit;
    }
}