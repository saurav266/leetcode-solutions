class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n= nums.length;
        Map<Integer,Integer> mp= new HashMap<>();

        for(int i=0;i<n;i++){
            int key= nums[i];
            if(mp.containsKey(key)){
                int idx= mp.get(key);

                int diff= Math.abs(i-idx);
                if(diff<=k) return true;
            }
            mp.put(nums[i],i);
        }
        return false;
    }
}