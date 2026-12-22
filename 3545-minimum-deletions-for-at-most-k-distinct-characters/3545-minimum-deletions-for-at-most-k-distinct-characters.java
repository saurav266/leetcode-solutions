class Solution {
    public int minDeletion(String s, int k) {
        int n= s.length();
        int[] freq= new int[26];
       

        for (char c : s.toCharArray()) { 
            freq[c - 'a']++;
        }
        Arrays.sort(freq);

        int distinct=0;
        for (int num : freq) {
            if (num > 0)
                distinct++;
        }

        int remove = distinct - k;
        if (distinct - k <= 0) { // Check whether we have to remove any characters?
            return 0;
        }
        int start = 26 - distinct; // Index to start from a non zero freq element

        int ans = 0;
        for (int i = start; i < start + remove; i++) {
            ans += freq[i];
        }

        return ans;
    }
}