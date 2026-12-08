
class Solution {
    public boolean baseEquivalent(int n, int m) {

        for (int b = 2; b <= 32; b++) {

            int num = n;
            int digits = 0;

            while (num > 0) {
                digits++;
                num /= b;
            }

            if (digits == m) {
                return true;
            }
        }

        return false;
    }
}
