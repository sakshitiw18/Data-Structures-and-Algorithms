class Solution {
    public int[] closestDivisors(int num) {
        int[] a = closest(num + 1);
        int[] b = closest(num + 2);
        return Math.abs(a[0] - a[1]) <= Math.abs(b[0] - b[1]) ? a : b;
    }

    private int[] closest(int n) {
        for (int i = (int) Math.sqrt(n); i >= 1; i--) {
            if (n % i == 0) {
                return new int[]{i, n / i};
            }
        }
        return new int[]{1, n};
    }
}