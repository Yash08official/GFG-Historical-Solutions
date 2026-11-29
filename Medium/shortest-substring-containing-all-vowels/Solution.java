class Solution {
    public int substrWithVowels(String s1, String s2) {

        int[] required = new int[26];

        for (char ch : s1.toCharArray()) {
            required[ch - 'a'] = 1;
        }

        int[] window = new int[26];

        int requiredCount = s1.length();
        int formed = 0;

        int left = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < s2.length(); right++) {

            char ch = s2.charAt(right);
            int index = ch - 'a';

            if (required[index] == 1) {
                window[index]++;

                if (window[index] == 1) {
                    formed++;
                }
            }

            while (formed == requiredCount) {

                minLength = Math.min(minLength, right - left + 1);

                char leftChar = s2.charAt(left);
                int leftIndex = leftChar - 'a';

                if (required[leftIndex] == 1) {
                    window[leftIndex]--;

                    if (window[leftIndex] == 0) {
                        formed--;
                    }
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? -1 : minLength;
    }
}
