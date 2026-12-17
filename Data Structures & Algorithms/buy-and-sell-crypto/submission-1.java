class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int prev= 101;
        for(int price : prices){
            if(price<prev){
                prev = price;
            }
            else profit = Math.max(profit,price-prev);
        }
        return profit;
        
    }
}
