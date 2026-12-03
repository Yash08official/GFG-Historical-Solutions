
import java.util.*;

class Solution {
    public int kthSmallest(int[][] mat, int k) {

        int n = mat.length;

        // Min Heap: {value, row, column}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        // Insert the first element of every row
        for (int i = 0; i < n; i++) {
            pq.add(new int[]{mat[i][0], i, 0});
        }

        int answer = -1;

        // Remove the smallest element k times
        for (int i = 0; i < k; i++) {

            int[] current = pq.poll();

            answer = current[0];

            int row = current[1];
            int col = current[2];

            // Insert the next element from the same row
            if (col + 1 < n) {
                pq.add(new int[]{
                    mat[row][col + 1],
                    row,
                    col + 1
                });
            }
        }

        return answer;
    }
}
