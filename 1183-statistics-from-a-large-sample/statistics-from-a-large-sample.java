class Solution {
    public double[] sampleStats(int[] count) {
        double min = -1, max = -1, mean = 0, median = 0, mode = 0;
        long sum = 0, total = 0;
        int maxFreq = 0;

        for (int i = 0; i < 256; i++) {
            if (count[i] > 0) {
                if (min == -1) min = i;
                max = i;
                sum += (long) i * count[i];
                total += count[i];

                if (count[i] > maxFreq) {
                    maxFreq = count[i];
                    mode = i;
                }
            }
        }

        mean = (double) sum / total;

        long mid1 = (total - 1) / 2;
        long mid2 = total / 2;
        long curr = 0;
        double m1 = 0, m2 = 0;

        for (int i = 0; i < 256; i++) {
            curr += count[i];

            if (curr > mid1 && m1 == 0 && mid1 != -1) {
                m1 = i;
            }

            if (curr > mid2) {
                m2 = i;
                break;
            }
        }

        median = (m1 + m2) / 2.0;

        return new double[]{min, max, mean, median, mode};
    }
}