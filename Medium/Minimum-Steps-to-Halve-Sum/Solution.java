
import java.util.*;

class Solution {
    public int minOperations(int[] arr) {

        // Max Heap to get the largest element
        PriorityQueue<Double> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        double sum = 0;

        // Calculate original sum and insert elements
        for (int num : arr) {
            sum += num;
            pq.add((double) num);
        }

        double target = sum / 2.0;
        int operations = 0;

        // Keep reducing until sum becomes half or less
        while (sum > target) {

            // Get the largest element
            double largest = pq.poll();

            // Halve it
            double reduced = largest / 2.0;

            // Update total sum
            sum -= reduced;

            // Insert the reduced value back
            pq.add(reduced);

            operations++;
        }

        return operations;
    }
}
