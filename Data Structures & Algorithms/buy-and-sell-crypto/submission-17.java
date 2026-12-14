class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length; 
        int bestBuy = prices[0];
        int profit = 0;
        
        for (int num : prices) {
            bestBuy = Math.min(bestBuy, num);
            profit = Math.max(num - bestBuy, profit);
        }
        return profit;
    }
}
