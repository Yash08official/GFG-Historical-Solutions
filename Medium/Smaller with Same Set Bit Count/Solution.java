
class Solution {
    public int countSmaller(int n) {

        int remainingOnes = Integer.bitCount(n);
        int answer = 0;

        for (int i = 30; i >= 0; i--) {

            if ((n & (1 << i)) != 0) {

                answer += combination(i, remainingOnes);

                remainingOnes--;
            }
        }

        return answer;
    }

    private int combination(int n, int r) {

        if (r < 0 || r > n) {
            return 0;
        }

        r = Math.min(r, n - r);

        long result = 1;

        for (int i = 0; i < r; i++) {
            result = result * (n - i) / (i + 1);
        }

        return (int) result;
    }
}
