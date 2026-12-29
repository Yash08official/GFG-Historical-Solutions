
class Solution {
    public int maximumTime(int[] amt, int k) {
        long totalGas = 0;

        for (int gas : amt) {
            totalGas += gas;
        }

        long low = 0;
        long high = totalGas / k;

        long answer = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (canRun(amt, k, mid)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) answer;
    }

    private boolean canRun(int[] amt, int k, long time) {
        long availableGas = 0;
        long requiredGas = (long) k * time;

        for (int gas : amt) {
            availableGas += Math.min((long) gas, time);

            if (availableGas >= requiredGas) {
                return true;
            }
        }

        return false;
    }
}
