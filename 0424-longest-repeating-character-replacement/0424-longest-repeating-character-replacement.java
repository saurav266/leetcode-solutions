class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        Map<Character,Integer> mp= new HashMap<>();
        int i=0;
        int j=0;
        int maxFreq=0;
        int ans=0;
        while(j<n){
            char ch=s.charAt(j);
            mp.put(ch,mp.getOrDefault(ch,0)+1);

            maxFreq= Math.max(maxFreq,mp.get(ch));
            if(j-i+1 - maxFreq >k){
                char left=s.charAt(i);
                mp.put(left,mp.get(left)-1);
                i++;
            }
            ans=Math.max(ans,j-i+1);
            j++;
        }
        return ans;
    }
}