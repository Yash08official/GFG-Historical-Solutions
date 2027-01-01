
class Solution {
    int countStrings(String s) {
        int n = s.length();
        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        long totalPairs = (long) n * (n - 1) / 2;
        long samePairs = 0;

        boolean hasDuplicate = false;

        for (int count : freq) {
            if (count > 1) {
                hasDuplicate = true;

                samePairs += (long) count * (count - 1) / 2;
            }
        }

        // Swaps of different characters produce unique strings
        long answer = totalPairs - samePairs;

        // Equal-character swaps produce the original string
        if (hasDuplicate) {
            answer++;
        }

        return (int) answer;
    }
}
