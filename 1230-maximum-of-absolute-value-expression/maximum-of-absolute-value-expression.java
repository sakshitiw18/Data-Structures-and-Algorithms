
class Solution {
    public int maxAbsValExpr(int[] arr1, int[] arr2) {
        int ans = 0;

        for (int mask = 0; mask < 4; mask++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for (int i = 0; i < arr1.length; i++) {
                int value = arr1[i] 
                    + ((mask & 1) == 0 ? arr2[i] : -arr2[i])
                    + ((mask & 2) == 0 ? i : -i);

                min = Math.min(min, value);
                max = Math.max(max, value);
            }

            ans = Math.max(ans, max - min);
        }

        return ans;
    }
}
