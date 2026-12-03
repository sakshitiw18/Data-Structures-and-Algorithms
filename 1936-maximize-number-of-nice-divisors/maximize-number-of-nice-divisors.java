
class Solution {

    static final int MOD = 1000000007;

    public int maxNiceDivisors(int primeFactors) {

        if (primeFactors <= 3) {
            return primeFactors;
        }

        long ans;

        if (primeFactors % 3 == 0) {
            ans = power(3, primeFactors / 3);
        } 
        else if (primeFactors % 3 == 1) {
            ans = power(3, (primeFactors / 3) - 1);
            ans = (ans * 4) % MOD;
        } 
        else {
            ans = power(3, primeFactors / 3);
            ans = (ans * 2) % MOD;
        }

        return (int) ans;
    }

    private long power(long a, long b) {

        long result = 1;

        while (b > 0) {

            if (b % 2 == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b = b / 2;
        }

        return result;
    }
}
