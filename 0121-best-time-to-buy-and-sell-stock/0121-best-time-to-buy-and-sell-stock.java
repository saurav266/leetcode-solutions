class Solution {
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int maxPro=0;
        int p=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            p= Math.min(p,prices[i]);
            maxPro=Math.max(maxPro,prices[i]-p);
        }
        return maxPro;
    }
}