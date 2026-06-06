class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length < 2)
            return 0;

        int buyPointer = 0, sellPointer = 1, ans = 0;
        int[] maxSellWithDate = {Integer.MIN_VALUE, -1};
        int[] minBuyWithDate = {Integer.MAX_VALUE, -1};
        
        while(sellPointer < prices.length){
            if(prices[sellPointer] >= maxSellWithDate[0] && sellPointer > minBuyWithDate[1]) {
                maxSellWithDate[0] = prices[sellPointer];
                maxSellWithDate[1] = sellPointer;
            }
            if(prices[buyPointer] <= minBuyWithDate[0]) {
                minBuyWithDate[0] = prices[buyPointer];
                minBuyWithDate[1] = buyPointer;
            }
            if(minBuyWithDate[1] >= maxSellWithDate[1]){
                minBuyWithDate[0] = Integer.MAX_VALUE;
                minBuyWithDate[1] = -1;
                maxSellWithDate[0] = Integer.MIN_VALUE;
                maxSellWithDate[1] = -1;
                continue;
            }
            if(maxSellWithDate[0] - minBuyWithDate[0] >= ans && maxSellWithDate[1] > minBuyWithDate[1]) 
                ans = maxSellWithDate[0] - minBuyWithDate[0];
            buyPointer++; sellPointer++;
        }

        return ans;
    }
}
