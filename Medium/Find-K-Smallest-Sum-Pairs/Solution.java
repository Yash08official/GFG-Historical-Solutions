
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> kSmallestPair(
            int[] arr1, int[] arr2, int k) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Compare pairs using their actual array values
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> Long.compare(
                (long) arr1[x[0]] + arr2[x[1]],
                (long) arr1[y[0]] + arr2[y[1]]
            )
        );

        HashSet<Long> visited = new HashSet<>();

        pq.add(new int[]{0, 0});
        visited.add(0L);

        while (k > 0 && !pq.isEmpty()) {

            int[] current = pq.poll();

            int i = current[0];
            int j = current[1];

            ArrayList<Integer> pair = new ArrayList<>();
            pair.add(arr1[i]);
            pair.add(arr2[j]);
            result.add(pair);

            // Move to the next element in arr1
            if (i + 1 < arr1.length) {
                long key = (long) (i + 1) * arr2.length + j;

                if (visited.add(key)) {
                    pq.add(new int[]{i + 1, j});
                }
            }

            // Move to the next element in arr2
            if (j + 1 < arr2.length) {
                long key = (long) i * arr2.length + (j + 1);

                if (visited.add(key)) {
                    pq.add(new int[]{i, j + 1});
                }
            }

            k--;
        }

        return result;
    }
}
