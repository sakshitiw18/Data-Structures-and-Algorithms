class Solution {
    public boolean areSimilar(int[][] mat, int k) {
        int m = mat[0].length;

        k = k % m;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < m; j++) {
                int newCol;

                if (i % 2 == 0) {
                    newCol = (j - k + m) % m;
                } else {
                    newCol = (j + k) % m;
                }

                if (mat[i][j] != mat[i][newCol]) {
                    return false;
                }
            }
        }

        return true;
    }
}