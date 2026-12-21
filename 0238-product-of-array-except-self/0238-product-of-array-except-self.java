class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n= nums.length;
        int[] pref= new int[n];
        pref[0]=1;
        int p= nums[0];

        for(int i=1;i<n;i++){
            pref[i]=p;
            p *=nums[i];
        }
        int[] suf= new int[n];
        suf[n-1]=1;
        p= nums[n-1];

        for(int i=n-2;i>=0;i--){
            suf[i]= p;
            p *=nums[i];
        }
        int[] ans= new int[n];

        for(int i=0;i<n;i++){
            ans[i]= pref[i]* suf[i];
        }
        return ans;
    }
}