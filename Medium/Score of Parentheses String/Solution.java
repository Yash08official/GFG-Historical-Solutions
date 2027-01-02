
class Solution {
    public int scoreOfParentheses(String s) {
        int depth = 0;
        int score = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                depth++;
            } else {
                depth--;

                // Check whether we found an immediate "()"
                if (s.charAt(i - 1) == '(') {
                    score += (1 << depth);
                }
            }
        }

        return score;
    }
}
