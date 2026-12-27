class Solution {
    public int countNicePairs(int[] nums) {
        int mod = 1000000007;
        Map<Integer, Integer> map = new HashMap<>();
        long ans = 0;

        for (int num : nums) {
            int diff = num - reverse(num);

            int count = map.getOrDefault(diff, 0);
            ans = (ans + count) % mod;

            map.put(diff, count + 1);
        }

        return (int) ans;
    }

    private int reverse(int num) {
        int rev = 0;

        while (num > 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }

        return rev;
    }
}
