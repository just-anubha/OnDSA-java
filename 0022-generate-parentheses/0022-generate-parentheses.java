
import java.util.*;

class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> ans = new ArrayList<>();

        solve(n, "", 0, 0, ans);

        return ans;
    }

    public void solve(int n, String str, int open, int close, List<String> ans) {

        // Base condition
        if (str.length() == 2 * n) {
            ans.add(str);
            return;
        }

        // Add opening bracket
        if (open < n) {
            solve(n, str + "(", open + 1, close, ans);
        }

        // Add closing bracket
        if (close < open) {
            solve(n, str + ")", open, close + 1, ans);
        }
    }
}
