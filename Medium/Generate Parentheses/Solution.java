
class Solution {

    public ArrayList<String> generateParentheses(int n) {

        ArrayList<String> ans = new ArrayList<>();

        int pairs = n / 2;

        generate("", 0, 0, pairs, ans);

        return ans;
    }

    private void generate(String current,
                          int open,
                          int close,
                          int pairs,
                          ArrayList<String> ans) {

        // Base case: all brackets are used
        if (current.length() == pairs * 2) {
            ans.add(current);
            return;
        }

        // Add opening bracket
        if (open < pairs) {
            generate(current + "(", open + 1, close, pairs, ans);
        }

        // Add closing bracket only if it has a matching opening bracket
        if (close < open) {
            generate(current + ")", open, close + 1, pairs, ans);
        }
    }
}
