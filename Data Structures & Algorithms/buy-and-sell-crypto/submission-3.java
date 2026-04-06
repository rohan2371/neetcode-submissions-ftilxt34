class Solution {
    public int maxProfit(int[] prices) {
        
        int min = Integer.MAX_VALUE;
        int curr_max_profit = 0;
        int curr_min = prices[0];
        int n = prices.length;

        for(int i=1;i<n;i++){
            if(curr_min > prices[i])
                curr_min = prices[i];

            if(prices[i] - curr_min > curr_max_profit )
            {
                curr_max_profit = prices[i] - curr_min;
            }
        }

        return curr_max_profit;
    }
}
