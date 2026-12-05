class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        int minPrice = prices[0];
        int profit;
        for(int i = 1;i < n; i++){
            if(minPrice > prices[i]){
                minPrice = prices[i];
            }
            profit = prices[i] - minPrice;
            maxProfit = Math.max(profit,maxProfit);
        }
        return maxProfit;
    }
}