class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int minPrice = prices[0];
        int maxProfit = 0;
        for(int i=0;i<n;i++)
        {
            if(prices[i]-minPrice > maxProfit)
            {
                maxProfit = prices[i]-minPrice;
            }
            if(prices[i]<minPrice)
                {
                    minPrice = prices[i];
                }
        }
        return maxProfit;
    }
}