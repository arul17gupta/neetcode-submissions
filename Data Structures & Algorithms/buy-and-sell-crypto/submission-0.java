class Solution {
    public int maxProfit(int[] prices) {
     int n = prices.length;
     int ans = 0;
     int low = Integer.MAX_VALUE;
     for(int i = 0 ; i<n;i++){
        low = Math.min(low,prices[i]);
        int profit = prices[i]-low;
        ans= Math.max(ans,profit);
     }   
     return ans;
    }
}
