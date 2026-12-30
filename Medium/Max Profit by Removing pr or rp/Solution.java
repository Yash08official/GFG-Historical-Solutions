
class Solution {
    public int solve(int x, int y, String s) {
        int profit = 0;

        StringBuilder stack = new StringBuilder();

        if (x >= y) {
            // First remove "pr"
            for (char ch : s.toCharArray()) {
                int n = stack.length();

                if (ch == 'r' && n > 0 &&
                    stack.charAt(n - 1) == 'p') {

                    stack.deleteCharAt(n - 1);
                    profit += x;
                } else {
                    stack.append(ch);
                }
            }

            // Then remove "rp"
            String remaining = stack.toString();
            stack.setLength(0);

            for (char ch : remaining.toCharArray()) {
                int n = stack.length();

                if (ch == 'p' && n > 0 &&
                    stack.charAt(n - 1) == 'r') {

                    stack.deleteCharAt(n - 1);
                    profit += y;
                } else {
                    stack.append(ch);
                }
            }

        } else {
            // First remove "rp"
            for (char ch : s.toCharArray()) {
                int n = stack.length();

                if (ch == 'p' && n > 0 &&
                    stack.charAt(n - 1) == 'r') {

                    stack.deleteCharAt(n - 1);
                    profit += y;
                } else {
                    stack.append(ch);
                }
            }

            // Then remove "pr"
            String remaining = stack.toString();
            stack.setLength(0);

            for (char ch : remaining.toCharArray()) {
                int n = stack.length();

                if (ch == 'r' && n > 0 &&
                    stack.charAt(n - 1) == 'p') {

                    stack.deleteCharAt(n - 1);
                    profit += x;
                } else {
                    stack.append(ch);
                }
            }
        }

        return profit;
    }
}
