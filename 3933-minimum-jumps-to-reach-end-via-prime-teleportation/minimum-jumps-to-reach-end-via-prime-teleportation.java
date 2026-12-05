import java.util.*;

class Solution {
    public int minJumps(int[] nums) {
        int n = nums.length;

        if (n == 1) return 0;

        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }

        int[] spf = new int[max + 1];

        for (int i = 0; i <= max; i++) {
            spf[i] = i;
        }

        for (int i = 2; i * i <= max; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= max; j += i) {
                    if (spf[j] == j) {
                        spf[j] = i;
                    }
                }
            }
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x = nums[i];

            while (x > 1) {
                int p = spf[x];

                map.computeIfAbsent(p, k -> new ArrayList<>()).add(i);

                while (x % p == 0) {
                    x /= p;
                }
            }
        }

        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0);
        dist[0] = 0;

        while (!q.isEmpty()) {
            int i = q.poll();

            if (i == n - 1) {
                return dist[i];
            }

            if (i - 1 >= 0 && dist[i - 1] == -1) {
                dist[i - 1] = dist[i] + 1;
                q.offer(i - 1);
            }

            if (i + 1 < n && dist[i + 1] == -1) {
                dist[i + 1] = dist[i] + 1;
                q.offer(i + 1);
            }

            int val = nums[i];

            if (val > 1 && spf[val] == val) {
                List<Integer> list = map.get(val);

                if (list != null) {
                    for (int next : list) {
                        if (dist[next] == -1) {
                            dist[next] = dist[i] + 1;
                            q.offer(next);
                        }
                    }

                    map.remove(val);
                }
            }
        }

        return -1;
    }
}