class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList<>();

        String[] mapping = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        solve(0, digits, new StringBuilder(), ans, mapping);

        return ans;
    }

    public void solve(int index, String digits,
                      StringBuilder current,
                      List<String> ans,
                      String[] mapping) {

        // Base case
        if (index == digits.length()) {
            ans.add(current.toString());
            return;
        }

        // Get letters
        String letters = mapping[digits.charAt(index) - '0'];

        // Explore choices
        for (int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            // Choose
            current.append(ch);

            // Explore
            solve(index + 1, digits, current, ans, mapping);

            // Undo
            current.deleteCharAt(current.length() - 1);
        }
    }
}