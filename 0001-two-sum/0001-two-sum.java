class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans= new int[2];
        int n= nums.length;
        Map<Integer,Integer> mp= new HashMap<>();
       // Arrays.sort(nums);
        for(int i=0;i<n;i++){
            int rem= target-nums[i];

            if(mp.containsKey(rem)){
                ans[0]=mp.get(rem);
                ans[1]=i;
                break;
            }else{
                mp.put(nums[i],i);
            }
        }
        return ans;
    }
}