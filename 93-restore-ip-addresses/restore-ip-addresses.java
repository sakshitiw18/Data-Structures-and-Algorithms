class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();

        if (s.length() < 4 || s.length() > 12) {
            return ans;
        }

        backtrack(s, 0, 0, new StringBuilder(), ans);

        return ans;
    }

    public void backtrack(String s, int index, int parts,
                          StringBuilder path, List<String> ans) {

        if (parts == 4) {
            if (index == s.length()) {
                ans.add(path.toString());
            }
            return;
        }

        int remaining = s.length() - index;

        if (remaining < 4 - parts || remaining > 3 * (4 - parts)) {
            return;
        }

        int len = path.length();

        for (int i = 1; i <= 3 && index + i <= s.length(); i++) {
            String part = s.substring(index, index + i);

            if (part.length() > 1 && part.charAt(0) == '0') {
                break;
            }

            int num = Integer.parseInt(part);

            if (num > 255) {
                break;
            }

            if (parts > 0) {
                path.append(".");
            }

            path.append(part);

            backtrack(s, index + i, parts + 1, path, ans);

            path.setLength(len);
        }
    }
}