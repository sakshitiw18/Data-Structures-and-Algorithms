class Solution {
    public int numWays(String s) {
        int mod = 1000000007;
        int ones = 0;

        for (char c : s.toCharArray()) {
            if (c == '1') ones++;
        }

        int n = s.length();

        if (ones % 3 != 0) return 0;

        if (ones == 0) {
            return (int) ((long) (n - 1) * (n - 2) / 2 % mod);
        }

        int count = ones / 3;
        int first = 0, second = 0;
        int seen = 0;

        for (char c : s.toCharArray()) {
            if (c == '1') seen++;

            if (seen == count && c == '0') first++;
            if (seen == 2 * count && c == '0') second++;
        }

        return (int) ((long) (first + 1) * (second + 1) % mod);
    }
}