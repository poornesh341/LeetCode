class Solution {
    public int maxProfit(int[] prices) {
        // greedy approach
        int maxProfit = 0;
        for(int i = 0; i< prices.length-1;i++){
            if(prices[i] < prices[i+1]){
                int profit = prices[i+1] - prices[i];
                maxProfit += profit;
            }
        }
        return maxProfit;
    }
}