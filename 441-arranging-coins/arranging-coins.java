class Solution {
    public int arrangeCoins(int n) {
        int count = 0;
        int coins = 1;

        while (n >= coins) {
            n -= coins;
            count++;
            coins++;
        }

        return count;
    }
}