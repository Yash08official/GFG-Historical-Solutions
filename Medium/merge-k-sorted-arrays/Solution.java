import java.util.*;

class Solution {

    public ArrayList<Integer> mergeArrays(int[][] mat) {

        ArrayList<Integer> result = new ArrayList<>();

        // Min Heap based on element value
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int n = mat.length;

        // Insert the first element of every row
        for (int i = 0; i < n; i++) {
            if (mat[i].length > 0) {
                pq.add(new int[]{mat[i][0], i, 0});
            }
        }

        // Process elements until the heap becomes empty
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int value = current[0];
            int row = current[1];
            int col = current[2];

            // Add smallest element to result
            result.add(value);

            // Insert the next element from the same row
            if (col + 1 < mat[row].length) {

                pq.add(new int[]{
                    mat[row][col + 1],
                    row,
                    col + 1
                });
            }
        }

        return result;
    }
}
