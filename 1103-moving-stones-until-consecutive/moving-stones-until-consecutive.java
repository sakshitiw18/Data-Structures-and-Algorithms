class Solution {
    public int[] numMovesStones(int a, int b, int c) {
        int[] arr = {a, b, c};
        Arrays.sort(arr);

        int x = arr[0];
        int y = arr[1];
        int z = arr[2];

        int minMoves;
        int maxMoves;

        if (z - x == 2) {
            minMoves = 0;
        } 
        else if (y - x <= 2 || z - y <= 2) {
            minMoves = 1;
        } 
        else {
            minMoves = 2;
        }

        maxMoves = (y - x - 1) + (z - y - 1);

        return new int[]{minMoves, maxMoves};
    }
}