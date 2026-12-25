
class Solution {
    public boolean areKAnagrams(String s1, String s2, int k) {
        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        int changes = 0;

        for (int count : freq) {
            if (count > 0) {
                changes += count;
            }
        }

        return changes <= k;
    }
}
