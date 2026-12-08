class Solution {
    public int maxProfit(int[] prices) {
        int buyDay = 0;
        int sellDay = 0;
        int profit = 0;
        while(sellDay < prices.length){
            if(prices[buyDay] > prices[sellDay]){
                buyDay += 1;
            }else{
                profit = Math.max(profit, prices[sellDay] - prices[buyDay]);
                sellDay += 1;
            }
        }

        return profit;
    }
}