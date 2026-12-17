
import java.util.*;

class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        int total = 0;

        for (int num : nums) {
            total += num;
        }

        boolean possible = false;

        for (int k = 1; k < n; k++) {
            if ((total * k) % n == 0) {
                possible = true;
                break;
            }
        }

        if (!possible) return false;

        BitSet[] dp = new BitSet[n + 1];

        for (int i = 0; i <= n; i++) {
            dp[i] = new BitSet(total + 1);
        }

        dp[0].set(0);

        int count = 0;

        for (int num : nums) {
            count++;

            for (int k = count; k >= 1; k--) {
                for (int sum = total; sum >= num; sum--) {
                    if (dp[k - 1].get(sum - num)) {
                        dp[k].set(sum);
                    }
                }
            }
        }

        for (int k = 1; k < n; k++) {
            if ((total * k) % n == 0) {
                int target = (total * k) / n;

                if (dp[k].get(target)) {
                    return true;
                }
            }
        }

        return false;
    }
}
