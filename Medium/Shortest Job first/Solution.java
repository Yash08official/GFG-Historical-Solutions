
import java.util.*;

class Solution {
    static int solve(int bt[]) {
        Arrays.sort(bt);

        long waitingTime = 0;
        long totalWaitingTime = 0;

        for (int i = 0; i < bt.length; i++) {
            totalWaitingTime += waitingTime;
            waitingTime += bt[i];
        }

        return (int) (totalWaitingTime / bt.length);
    }
}
