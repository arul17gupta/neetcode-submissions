class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int max = 0;
        int i = 0, j = 1;
        while (j < n) {
            if(prices[j]>prices[i]){
            int profit = prices[j] - prices[i];
            max = Math.max(max, profit);

            }else{

            i = j;
            }
            j++;

        }
        return max;
    }
}
