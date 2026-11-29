class Solution {
    public int substrCount(String s, int k) {

        int n = s.length();

        int[] freq = new int[26];

        int left = 0;
        int distinct = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {

            // Add current character
            int index = s.charAt(right) - 'a';

            freq[index]++;

            if (freq[index] == 1) {
                distinct++;
            }

            // Maintain window size k
            if (right - left + 1 > k) {

                int leftIndex = s.charAt(left) - 'a';

                freq[leftIndex]--;

                if (freq[leftIndex] == 0) {
                    distinct--;
                }

                left++;
            }

            // Check exactly k characters and k-1 distinct
            if (right - left + 1 == k && distinct == k - 1) {
                count++;
            }
        }

        return count;
    }
}
