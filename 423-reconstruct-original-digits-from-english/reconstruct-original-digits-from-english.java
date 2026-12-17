
class Solution {
    public String originalDigits(String s) {

        int[] count = new int[10];

        for (char c : s.toCharArray()) {
            if (c == 'z') count[0]++;
            if (c == 'w') count[2]++;
            if (c == 'u') count[4]++;
            if (c == 'x') count[6]++;
            if (c == 'g') count[8]++;
            if (c == 'o') count[1]++;
            if (c == 'h') count[3]++;
            if (c == 'f') count[5]++;
            if (c == 's') count[7]++;
            if (c == 'i') count[9]++;
        }

        count[1] -= count[0] + count[2] + count[4];
        count[3] -= count[8];
        count[5] -= count[4];
        count[7] -= count[6];
        count[9] -= count[5] + count[6] + count[8];

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i <= 9; i++) {
            while (count[i] > 0) {
                ans.append(i);
                count[i]--;
            }
        }

        return ans.toString();
    }
}
