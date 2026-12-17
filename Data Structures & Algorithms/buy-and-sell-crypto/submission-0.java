class Solution {
    public int maxProfit(int[] prices) {
        int max = -1;
        int [] suffix = new int [prices.length];
        for(int i = prices.length-1; i >= 0; i--){
            if(prices[i]>max){
                max = prices[i];
            }
            suffix[i]=max;
        }
        int ans = 0;
        for(int i = 0; i < prices.length; i++){
            ans = Math.max(ans,suffix[i]-prices[i]);
        }
        return ans;
        
    }
}
