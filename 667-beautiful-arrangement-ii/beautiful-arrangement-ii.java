class Solution {
    public int[] constructArray(int n, int k) {
        int[] ans = new int[n];
        int l = 1, r = n;
        int i = 0;

        while (l <= r) {
            if (k > 1) {
                if (k % 2 == 1) {
                    ans[i++] = l++;
                } else {
                    ans[i++] = r--;
                }
                k--;
            } else {
                ans[i++] = l++;
            }
        }

        return ans;
    }
}