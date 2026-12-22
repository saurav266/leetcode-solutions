class Solution {
    public int pivotIndex(int[] nums) {
        int n= nums.length;
        int ans=-1;
        int[] pref=new int[n];
        pref[0]=nums[0];
        for(int i=1;i<n;i++){
            pref[i] =pref[i-1]+nums[i];
        }

        int[] suf= new int[n];
        suf[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            suf[i] =suf[i+1]+nums[i];
        }

        for(int i=0;i<n;i++){
            if(pref[i]==suf[i]){
                return i;
           
            }
        }
        return ans;
    }
}