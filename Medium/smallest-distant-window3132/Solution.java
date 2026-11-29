class Solution {
    public int findSubString(String s) {
        int n = s.length();

        int[] freq = new int[26];

        // Count distinct characters in the string
        int distinct = 0;

        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';

            if (freq[index] == 0) {
                distinct++;
            }

            freq[index]++;
        }

        // Reset frequency array for sliding window
        int[] window = new int[26];

        int left = 0;
        int count = 0;
        int minLength = n;

        for (int right = 0; right < n; right++) {

            int index = s.charAt(right) - 'a';

            if (window[index] == 0) {
                count++;
            }

            window[index]++;

            // When all distinct characters are present
            while (count == distinct) {

                minLength = Math.min(minLength, right - left + 1);

                int leftIndex = s.charAt(left) - 'a';
                window[leftIndex]--;

                if (window[leftIndex] == 0) {
                    count--;
                }

                left++;
            }
        }

        return minLength;
    }
}
