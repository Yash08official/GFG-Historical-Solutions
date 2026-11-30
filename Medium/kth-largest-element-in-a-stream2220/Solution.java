import java.util.*;

class Solution {
    static ArrayList<Integer> kthLargest(int[] arr, int k) {

        ArrayList<Integer> result = new ArrayList<>();

        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : arr) {

            // Insert current element
            pq.add(num);

            // Maintain heap size at most k
            if (pq.size() > k) {
                pq.poll();
            }

            // Kth largest exists only when heap has k elements
            if (pq.size() < k) {
                result.add(-1);
            } else {
                result.add(pq.peek());
            }
        }

        return result;
    }
}
