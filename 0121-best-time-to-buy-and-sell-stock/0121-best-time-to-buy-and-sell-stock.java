class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int buy = prices[0];

        for(int i=1; i<prices.length; i++) {
            if(prices[i] > buy) res = Math.max(res,prices[i]-buy);
            else buy = prices[i];
        }

        return res;
    }
}