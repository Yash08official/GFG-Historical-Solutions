
class Solution {
    public int waterTank(int[] tanks, int x, int w) {
        long totalWater = 0;

        for (int water : tanks) {

            // Tank is already within its capacity
            if (water <= x) {
                totalWater += water;
                continue;
            }

            long excess = (long) water - x;

            // Calculate full transfers and remaining water
            long fullTransfers = excess / (x + w);
            long remaining = excess % (x + w);

            // Calculate total wastage
            long wastage = fullTransfers * w
                         + Math.min(remaining, (long) w);

            // Add water remaining after transfers
            totalWater += water - wastage;
        }

        return (int) totalWater;
    }
}
