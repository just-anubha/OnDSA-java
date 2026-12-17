
class Solution {

    public List<String> generateParenthesis(int n) {

        List<String> ans = new ArrayList<>();
        StringBuilder str = new StringBuilder();

        solve(n, str, 0, 0, ans);

        return ans;
    }

    public void solve(int n, StringBuilder str,
                      int open, int close, List<String> ans) {

        // Base condition
        if (str.length() == 2 * n) {
            ans.add(str.toString());
            return;
        }

        // Add opening bracket
        if (open < n) {
            str.append('(');
            solve(n, str, open + 1, close, ans);
            str.deleteCharAt(str.length() - 1);
        }

        // Add closing bracket
        if (close < open) {
            str.append(')');
            solve(n, str, open, close + 1, ans);
            str.deleteCharAt(str.length() - 1);
        }
    }
}
