
class Solution {
    public int numOfWays(int n, int m) {

        long totalSquares = (long) n * m;

        // Total ways to place two different knights
        long totalWays = totalSquares * (totalSquares - 1);

        // Attacking arrangements in 2 x 3 rectangles
        long attack1 = 0;

        if (n >= 2 && m >= 3) {
            attack1 = 4L * (n - 1) * (m - 2);
        }

        // Attacking arrangements in 3 x 2 rectangles
        long attack2 = 0;

        if (n >= 3 && m >= 2) {
            attack2 = 4L * (n - 2) * (m - 1);
        }

        long attackingWays = attack1 + attack2;

        return (int) (totalWays - attackingWays);
    }
}
