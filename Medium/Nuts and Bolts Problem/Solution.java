
class Solution {
    public void matchPairs(char[] nuts, char[] bolts) {
        char[] order = {'!', '#', '$', '%', '&', '*', '?', '@', '^'};

        int pos = 0;

        for (char ch : order) {
            for (int j = pos; j < nuts.length; j++) {
                if (nuts[j] == ch) {
                    char temp = nuts[pos];
                    nuts[pos] = nuts[j];
                    nuts[j] = temp;
                    break;
                }
            }

            for (int j = pos; j < bolts.length; j++) {
                if (bolts[j] == ch) {
                    char temp = bolts[pos];
                    bolts[pos] = bolts[j];
                    bolts[j] = temp;
                    break;
                }
            }

            // Move to the next position only if this character exists
            boolean found = false;
            for (int j = 0; j < nuts.length; j++) {
                if (nuts[j] == ch) {
                    found = true;
                    break;
                }
            }

            if (found) {
                pos++;
            }
        }
    }
}
