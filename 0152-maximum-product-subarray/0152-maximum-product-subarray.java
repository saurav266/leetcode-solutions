class Solution {
    public int maxProduct(int[] nums) {
        int n= nums.length;
        int maxPro=Integer.MIN_VALUE;;
        int Pro=1;
        for(int i=0;i<n;i++){
            Pro *=nums[i];
            maxPro=Math.max(maxPro,Pro);
            if(Pro==0 ) Pro=1;
        }
        Pro=1;
        for(int i=n-1;i>=0;i--){
            Pro *=nums[i];
            maxPro=Math.max(Pro,maxPro);
            if(Pro==0) Pro=1;
        }
        return maxPro;
    }

}