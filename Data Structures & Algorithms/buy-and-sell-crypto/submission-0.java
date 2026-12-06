class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice=0,maxProfit=0;
        for(int sellPrice=0;sellPrice<prices.length;sellPrice++)
        {
            if(prices[buyPrice]<prices[sellPrice])
            {
                maxProfit=Math.max(maxProfit,prices[sellPrice]-prices[buyPrice]);
            }
            if(prices[buyPrice]>prices[sellPrice])
            {
                buyPrice=sellPrice;
            }
        }
        return maxProfit;
    }
}
