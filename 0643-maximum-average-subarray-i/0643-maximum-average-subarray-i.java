class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n= nums.length;
        int[] pref= new int[n+1];
        pref[0]=nums[0];

        for(int i=0;i<n;i++){
            pref[i+1] = pref[i]+nums[i];
        }

        double ans=0;
        int sum=Integer.MIN_VALUE;
        for(int i=0;i<=n-k;i++){
            int curr=pref[i+k]-pref[i];
            sum = Math.max(curr,sum);
        }
        return (double) sum/k;
    }
}