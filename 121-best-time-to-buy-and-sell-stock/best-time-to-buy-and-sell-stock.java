class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            ans=Math.min(prices[i],ans);
            profit=Math.max(profit,prices[i]-ans);
        }
        return profit;
    }
}