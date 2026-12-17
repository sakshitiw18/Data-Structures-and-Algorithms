
class Solution {
    public int primePalindrome(int n) {
        if (n <= 2) return 2;
        if (n <= 3) return 3;
        if (n <= 5) return 5;
        if (n <= 7) return 7;
        if (n <= 11) return 11;

        for (int len = 1; len <= 9; len++) {
            int start = (int) Math.pow(10, len - 1);
            int end = (int) Math.pow(10, len);

            for (int i = start; i < end; i++) {
                String s = String.valueOf(i);
                StringBuilder rev = new StringBuilder(s).reverse();

                int palindrome = Integer.parseInt(
                    s + rev.substring(1)
                );

                if (palindrome >= n && isPrime(palindrome)) {
                    return palindrome;
                }
            }
        }

        return -1;
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
}
