import java.util.*;

class Solution {

    public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {

        int n = a.length;

        // Step 1: Sort both arrays in descending order
        Arrays.sort(a);
        Arrays.sort(b);

        reverse(a);
        reverse(b);

        // Max Heap: stores {sum, i, j}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(y[0], x[0])
        );

        // Store visited index pairs
        HashSet<Long> visited = new HashSet<>();

        ArrayList<Integer> result = new ArrayList<>();

        // Start with the largest possible sum
        pq.add(new int[]{a[0] + b[0], 0, 0});
        visited.add(0L);

        while (result.size() < k && !pq.isEmpty()) {

            int[] current = pq.poll();

            int sum = current[0];
            int i = current[1];
            int j = current[2];

            // Add maximum sum to result
            result.add(sum);

            // Generate next pair (i + 1, j)
            if (i + 1 < n) {

                long key = (long) (i + 1) * n + j;

                if (visited.add(key)) {
                    pq.add(new int[]{
                        a[i + 1] + b[j],
                        i + 1,
                        j
                    });
                }
            }

            // Generate next pair (i, j + 1)
            if (j + 1 < n) {

                long key = (long) i * n + (j + 1);

                if (visited.add(key)) {
                    pq.add(new int[]{
                        a[i + 1] + b[j],
                        i,
                        j + 1
                    });
                }
            }
        }

        return result;
    }

    // Reverse the sorted array
    private void reverse(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
