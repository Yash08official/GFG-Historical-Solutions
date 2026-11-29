class Solution {
    public int countSubstr(String s, int k) {
        return countAtMostK(s, k) - countAtMostK(s, k - 1);
    }

    private int countAtMostK(String s, int k) {
        if (k == 0) {
            return 0;
        }

        int[] freq = new int[26];

        int left = 0;
        int distinct = 0;
        long count = 0;

        for (int right = 0; right < s.length(); right++) {

            // Add the current character
            int index = s.charAt(right) - 'a';

            if (freq[index] == 0) {
                distinct++;
            }

            freq[index]++;

            // Shrink window if distinct characters exceed k
            while (distinct > k) {
                int leftIndex = s.charAt(left) - 'a';

                freq[leftIndex]--;

                if (freq[leftIndex] == 0) {
                    distinct--;
                }

                left++;
            }

            // Count valid substrings ending at right
            count += right - left + 1;
        }

        return (int) count;
    }
}
