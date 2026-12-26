class Solution {
    public long[] kthPalindrome(int[] queries, int intLength) {
        long[] ans = new long[queries.length];

        int half = (intLength + 1) / 2;

        long start = (long) Math.pow(10, half - 1);
        long end = (long) Math.pow(10, half) - 1;

        for (int i = 0; i < queries.length; i++) {
            long num = start + queries[i] - 1;

            if (num > end) {
                ans[i] = -1;
                continue;
            }

            String s = String.valueOf(num);
            StringBuilder sb = new StringBuilder(s);

            int j = intLength % 2 == 0 ? s.length() - 1 : s.length() - 2;

            while (j >= 0) {
                sb.append(s.charAt(j));
                j--;
            }

            ans[i] = Long.parseLong(sb.toString());
        }

        return ans;
    }
}