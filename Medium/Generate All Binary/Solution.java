
class Solution {

    public ArrayList<String> binstr(int n) {

        ArrayList<String> ans = new ArrayList<>();

        generate("", n, ans);

        return ans;
    }

    private void generate(String current,
                          int n,
                          ArrayList<String> ans) {

        // Base case: binary string length becomes n
        if (current.length() == n) {
            ans.add(current);
            return;
        }

        // Choice 1: Add 0
        generate(current + "0", n, ans);

        // Choice 2: Add 1
        generate(current + "1", n, ans);
    }
}
