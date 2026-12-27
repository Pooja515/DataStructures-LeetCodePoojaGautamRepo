class Solution {
    public int maxProfit(int[] prices) {
      int maxi= 0;
      int buy = prices[0];
      for(int i=1;i<prices.length;i++){
        buy = Math.min(buy,prices[i]);
        int profit = prices[i] - buy;
        maxi = Math.max(maxi,profit);
      }  

      return maxi;
    }
}