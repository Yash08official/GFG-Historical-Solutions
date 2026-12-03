
import java.util.*;

class Solution {
    public int maxAmount(int[] arr, int k) {
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        // Add all sellers' ticket counts to the max heap
        for (int tickets : arr) {
            pq.add(tickets);
        }

        long MOD = 1000000007L;
        long amount = 0;

        // Sell at most k tickets
        while (k > 0 && !pq.isEmpty()) {

            // Get the highest available ticket price
            int tickets = pq.poll();

            // Add this ticket's price
            amount = (amount + tickets) % MOD;

            // One ticket is sold, so decrease the count
            tickets--;

            // Add the seller back if tickets are still available
            if (tickets > 0) {
                pq.add(tickets);
            }

            k--;
        }

        return (int) amount;
    }
}
