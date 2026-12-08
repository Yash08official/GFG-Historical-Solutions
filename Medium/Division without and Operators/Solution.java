
class Solution {
    public int divide(int a, int b) {

        if (b == 0) return Integer.MAX_VALUE;

        boolean negative = (a < 0) ^ (b < 0);

        long dividend = Math.abs((long) a);
        long divisor = Math.abs((long) b);

        long quotient = 0;

        for (int shift = 31; shift >= 0; shift--) {

            if ((dividend >> shift) >= divisor) {
                dividend -= (divisor << shift);
                quotient += (1L << shift);
            }
        }

        if (negative) {
            quotient = -quotient;
        }

        return (int) quotient;
    }
}
