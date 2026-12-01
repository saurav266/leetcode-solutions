class Solution {
    public boolean canAliceWin(int n) {
        int re = 10;
        int turn = 0; // 0 -> Alice, 1 -> Bob

        while (re > 0) {
            if (n < re) {
                return turn == 1;
            }

            n -= re;
            re--;
            turn ^= 1;
        }

        return false;
    }
}