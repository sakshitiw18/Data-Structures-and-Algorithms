class Solution {
    public int maxDistToClosest(int[] seats) {

        int n = seats.length;
        int last = -1;
        int maxDist = 0;

        for (int i = 0; i < n; i++) {

            if (seats[i] == 1) {

                if (last == -1) {
                    maxDist = i;
                } else {
                    maxDist = Math.max(maxDist, (i - last) / 2);
                }

                last = i;
            }
        }

        maxDist = Math.max(maxDist, n - 1 - last);

        return maxDist;
    }
}