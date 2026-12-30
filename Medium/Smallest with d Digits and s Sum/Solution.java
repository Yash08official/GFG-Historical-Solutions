
class Solution {
    public String smallestNumber(int s, int d) {
        // Check if the required sum is possible
        if (s > 9 * d) {
            return "-1";
        }

        int[] digits = new int[d];

        // Reserve at least 1 for the first digit
        int remaining = s - 1;

        // Fill digits from right to left
        for (int i = d - 1; i >= 1; i--) {
            if (remaining >= 9) {
                digits[i] = 9;
                remaining -= 9;
            } else {
                digits[i] = remaining;
                remaining = 0;
            }
        }

        // Set the first digit
        digits[0] = remaining + 1;

        StringBuilder result = new StringBuilder();

        for (int digit : digits) {
            result.append(digit);
        }

        return result.toString();
    }
}
