class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int maxLen = 0;

        for (int num : set) {

            // Check if num is the starting number
            if (!set.contains(num - 1) || num == Integer.MIN_VALUE) {

                int cur = 1;
                int j = num;

                while (j != Integer.MAX_VALUE && set.contains(j + 1)) {
                    cur++;
                    j++;
                }

                maxLen = Math.max(maxLen, cur);
            }
        }

        return maxLen;
    }
}