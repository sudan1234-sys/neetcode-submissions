class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int prev = -1;
        for(int i = 0; i < prices.length; i++){
            int curr = prices[i];
            if(prev!=-1 && curr>prev) maxProfit+= curr-prev;
            prev = curr;
        }
        return maxProfit;
    }
}