
class Solution {
    public String reducedString(int k, String s) {
        int n = s.length();

        char[] stack = new char[n];
        int[] count = new int[n];

        int top = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            stack[top] = ch;

            if (top > 0 && stack[top - 1] == ch) {
                count[top] = count[top - 1] + 1;
            } else {
                count[top] = 1;
            }

            top++;

            // Remove exactly k consecutive identical characters
            if (count[top - 1] == k) {
                top -= k;
            }
        }

        return new String(stack, 0, top);
    }
}
