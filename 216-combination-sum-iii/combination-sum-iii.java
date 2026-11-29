
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        solve(1, k, n, list, ans);

        return ans;
    }

    private void solve(int start, int k, int n,
                       List<Integer> list,
                       List<List<Integer>> ans) {

        if (list.size() == k && n == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (list.size() == k || n < 0) {
            return;
        }

        for (int i = start; i <= 9; i++) {
            list.add(i);

            solve(i + 1, k, n - i, list, ans);

            list.remove(list.size() - 1);
        }
    }
}
