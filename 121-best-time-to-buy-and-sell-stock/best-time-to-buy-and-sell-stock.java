class Solution {
    public int maxProfit(int[] prices) {
        int mini=prices[0];
        int maxx=0;

        int n=prices.length;

        for(int i=1;i<n;i++){
            if(prices[i]<mini){
                mini=prices[i];
            }
            else{
                int profit=prices[i]-mini;
                maxx=Math.max(maxx,profit);
            }
        }
        return maxx;
    }
}