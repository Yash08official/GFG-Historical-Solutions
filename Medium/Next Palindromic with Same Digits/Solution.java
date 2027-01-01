
class Solution {
    public String nextPalin(String n) {
        int len = n.length();
        int half = len / 2;

        char[] first = n.substring(0, half).toCharArray();

        // Step 1: Find the pivot
        int i = half - 2;

        while (i >= 0 && first[i] >= first[i + 1]) {
            i--;
        }

        // No greater permutation exists
        if (i < 0) {
            return "-1";
        }

        // Step 2: Find the smallest digit greater than pivot
        int j = half - 1;

        while (first[j] <= first[i]) {
            j--;
        }

        // Step 3: Swap pivot and successor
        char temp = first[i];
        first[i] = first[j];
        first[j] = temp;

        // Step 4: Reverse the suffix
        int left = i + 1;
        int right = half - 1;

        while (left < right) {
            temp = first[left];
            first[left] = first[right];
            first[right] = temp;

            left++;
            right--;
        }

        // Construct the palindrome
        StringBuilder result = new StringBuilder();

        result.append(first);

        // Add middle digit for odd-length strings
        if (len % 2 != 0) {
            result.append(n.charAt(half));
        }

        // Add reversed first half
        for (int k = half - 1; k >= 0; k--) {
            result.append(first[k]);
        }

        return result.toString();
    }
}
